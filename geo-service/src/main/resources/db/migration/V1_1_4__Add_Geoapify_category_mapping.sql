INSERT INTO geo.geo_service_categories(
	geo_services_id,
	basic_categories_id,
	name)
	SELECT
		gs.id,
		bc.id,
		bc.code
	FROM
		geo.geo_services gs
	CROSS JOIN
		geo.basic_categories bc
	WHERE gs.name = 'Geoapify';