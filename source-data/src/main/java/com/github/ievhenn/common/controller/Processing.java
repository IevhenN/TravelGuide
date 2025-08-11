package com.github.ievhenn.common.controller;

import com.github.ievhenn.osm.service.OsmLoader;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("osm")
@RequiredArgsConstructor
public class Processing {
    private final OsmLoader osmLoader;
    @PostMapping("load/tag")
    public String loadOsmTag(RedirectAttributes redirectAttributes){
        osmLoader.loadAllKeyTags();
        redirectAttributes.addFlashAttribute("successMessage","Загрузка тегов завершения");
//        dtoold.addAttribute("successMessage","Загрузка тегов завершения");
        return  "redirect:/admin";
    }

}
