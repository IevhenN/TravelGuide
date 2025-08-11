package com.github.ievhenn.category;

import com.github.ievhenn.category.dto.UserCategoryChangeRequest;
import com.github.ievhenn.category.model.UserCategory;
import com.github.ievhenn.category.dto.UserCategoryResponse;
import com.github.ievhenn.category.entity.BasicCategoryEntity;
import com.github.ievhenn.category.entity.UserCategoryEntity;
import com.github.ievhenn.category.model.Category;
import com.github.ievhenn.category.mapper.CategoryMapper;
import com.github.ievhenn.category.mapper.UserCategoryMapper;
import com.github.ievhenn.category.repository.BasicCategoryRepository;
import com.github.ievhenn.category.repository.UserCategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CategoryService {
    private final BasicCategoryRepository basicCategoryRepository;
    private final UserCategoryRepository userCategoryRepository;

    public List<UserCategoryResponse> getUserCategories() {
        return UserCategoryMapper.toUserCategoryResponse(
                userCategoryRepository.getUserCategory(null, null, null)
        );
    }

    @Transactional
    public void changeCategorySelection(UserCategoryChangeRequest request) {
        boolean isChecked = request.isChecked();
        List<Category> categoriesToProcess = new ArrayList<>();

        categoriesToProcess.addAll(getCategoriesChildren(request.getIdBasicCategory(), isChecked));
        categoriesToProcess.addAll(getParentCategoriesToAdd(request.getIdBasicCategory(), isChecked));

        if (isChecked) saveUserCategories(categoriesToProcess);
        else deleteUserCategories(categoriesToProcess);
    }

    private List<Category> getCategoriesChildren(Integer idBasicCategory, boolean isChecked) {

        Optional<BasicCategoryEntity> optionalCurrentCategory = basicCategoryRepository.findById(idBasicCategory);

        if (optionalCurrentCategory.isPresent()) {
            List<UserCategory> userCategories =
                    userCategoryRepository.getUserCategory(optionalCurrentCategory.get().getCode(), null, !isChecked);
            return CategoryMapper.fromUserCategoryDto(userCategories);
        } else {
            return new ArrayList<>();
        }
    }

    private List<Category> getParentCategoriesToAdd(Integer idBasicCategory, boolean isChecked) {
        List<Category> parentCategories = new ArrayList<>();

        Optional<BasicCategoryEntity> optionalCurrentBasicCategory = basicCategoryRepository.findById(idBasicCategory);
        if (optionalCurrentBasicCategory.isEmpty()) return parentCategories;
        BasicCategoryEntity currentBasicCategory = optionalCurrentBasicCategory.get();

        Optional<BasicCategoryEntity> optionalParentCategory = basicCategoryRepository.findFirstByCode(currentBasicCategory.getParent());
        if (optionalParentCategory.isEmpty()) return parentCategories;
        BasicCategoryEntity parentCategory = optionalParentCategory.get();

        if (!isChecked) {
            addParentRecursive(parentCategory, false, parentCategories);
        } else {

            List<UserCategory> userCategory = userCategoryRepository.getUserCategory(
                    null,
                    parentCategory.getCode(),
                    null);

            Map<Integer, UserCategory> checkedCategories = userCategory.
                    stream().collect(Collectors.toMap(UserCategory::getId, Function.identity()));

            checkedCategories.remove(currentBasicCategory.getId());

            if (checkedCategories.isEmpty()) {
                return parentCategories;
            }

            int quantityAllChildren = checkedCategories.size();
            int quantityCheckedChildren = checkedCategories.values().stream().filter(UserCategory::isChecked).toList().size();

            if (quantityAllChildren == quantityCheckedChildren) {
                addParentRecursive(parentCategory, isChecked, parentCategories);
            }
        }

        return parentCategories;
    }

    private void addParentRecursive(BasicCategoryEntity parentCategory, boolean isChecked, List<Category> parentCategoriesToAdd) {
        Category parentToAdd = CategoryMapper.fromBasicCategoryEntity(parentCategory);
        parentCategoriesToAdd.add(parentToAdd);
        parentCategoriesToAdd.addAll(getParentCategoriesToAdd(parentToAdd.getId(), isChecked));
    }

    private void saveUserCategories(List<Category> categoriesToProcess) {
        Set<Integer> basicCategoryIds = categoriesToProcess.stream().map(Category::getId).collect(Collectors.toSet());

        Map<Integer, UserCategoryEntity> existingUserCategory =
                userCategoryRepository.findAllByBasicCategory_IdIn(basicCategoryIds).stream().
                        collect(Collectors.toMap(UserCategoryEntity::getId, Function.identity()));

        Map<Integer, BasicCategoryEntity> findingBasicCategories =
                basicCategoryRepository.findAllById(basicCategoryIds).stream().
                        collect(Collectors.toMap(BasicCategoryEntity::getId, Function.identity()));

        List<UserCategoryEntity> savingUserCategory =
                categoriesToProcess.stream().
                        filter(e -> !existingUserCategory.containsKey(e.getId())).
                        map(e -> new UserCategoryEntity(null, findingBasicCategories.get(e.getId()))).
                        toList();

        userCategoryRepository.saveAll(savingUserCategory);
    }

    private void deleteUserCategories(List<Category> deleteRequest) {
        Set<Integer> basicCategoryIdsToDelete = deleteRequest.stream().map(Category::getId).collect(Collectors.toSet());

        userCategoryRepository.deleteByBasicCategory_IdIn(basicCategoryIdsToDelete);
    }
}
