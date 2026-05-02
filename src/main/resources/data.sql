INSERT IGNORE INTO items
(id, name, weight, item_value, category, image_path, level_number, description)
VALUES
-- ========================
-- NIVEAU 1 : CAMPEUR
-- ========================
(1, 'Eau', 2, 18, 'liquid', 'liquid/water.png', 1, 'Essentiel pour survivre mais lourd'),
(2, 'Soda', 1, 6, 'liquid', 'liquid/soda.png', 1, 'Peu utile, piege'),
(3, 'Marshmallow', 1, 10, 'food', 'food/marshmallow.png', 1, 'Bonus avec feu'),
(4, 'Chips', 1, 8, 'food', 'food/chips.png', 1, 'Faible rendement'),
(5, 'Barbecue', 3, 22, 'food', 'food/barbecue.png', 1, 'Tres rentable mais lourd'),
(6, 'Carte', 1, 14, 'tool', 'tool/map.png', 1, 'Sous-estime mais tres utile'),
(7, 'Torche', 1, 12, 'tool', 'tool/torch.png', 1, 'Bon ratio'),
(8, 'Tente', 4, 35, 'shelter', 'shelter/tent.png', 1, 'Cher en poids'),
(9, 'Jumelles', 1, 9, 'tool', 'tool/binoculars.png', 1, 'Objet piege'),
(10, 'Kit feu', 2, 17, 'tool', 'tool/firekit.png', 1, 'Synergie nourriture'),
-- ========================
-- NIVEAU 2 : ALPINISTE
-- ========================
(11, 'Corde', 3, 30, 'safety', 'cold/rope.png', 2, 'Indispensable pour progression et survie'),
(12, 'Piolet', 2, 24, 'safety', 'cold/iceaxe.png', 2, 'Outil critique sur terrain glacé'),
(13, 'Veste thermique', 2, 28, 'cold_gear', 'cold/jacket.png', 2, 'Priorité survie contre hypothermie'),
(14, 'Bottes', 3, 26, 'cold_gear', 'cold/boots.png', 2, 'Stabilite et securite de mouvement'),
(15, 'Gants', 1, 14, 'cold_gear', 'cold/gloves.png', 2, 'Protection essentielle des extremites'),
(16, 'Bonnet', 1, 12, 'cold_gear', 'cold/hat.png', 2, 'Reduction des pertes de chaleur'),
(17, 'Pantalon chaud', 2, 20, 'cold_gear', 'cold/pants.png', 2, 'Protection thermique importante'),
(18, 'Casque', 2, 22, 'safety', 'cold/helmet.png', 2, 'Protection contre chutes de pierres'),
(19, 'Eau', 2, 24, 'liquid', 'liquid/water.png', 2, 'Survie contre la dehydratation'),
(20, 'Boisson energetique', 1, 14, 'liquid', 'liquid/energy.png', 2, 'Boost endurance en effort'),
(21, 'Conserves', 1, 22, 'food', 'food/canned.png', 2, 'Energie stable et fiable'),
(22, 'Camera', 1, 6, 'gadget', 'gadget/camera.png', 2, 'Utile mais non vital'),
(23, 'Jumelles', 1, 5, 'gadget', 'gadget/binoculars.png', 2, 'Observation faible impact'),
(24, 'Drone', 2, 10, 'gadget', 'gadget/drone.png', 2, 'Peu utile en conditions extrêmes'),
(25, 'Barbecue', 3, 8, 'food', 'food/barbecue.png', 2, 'Quasi inutile en haute montagne'),
-- ========================
--  NIVEAU 3 : ALCHIMISTE
-- ========================
(26, 'Eau pure', 2, 12, 'water', 'alchemy/water_pure.png', 3, 'Stabilite elementaire'),
(27, 'Herbe de riviere', 1, 15, 'water', 'alchemy/river_herb.png', 3, 'Soin naturel'),
(28, 'Cristal marin', 3, 22, 'water', 'alchemy/sea_crystal.png', 3, 'Combo eau puissant'),
(29, 'Flamme primitive', 2, 16, 'fire', 'alchemy/primitive_flame.png', 3, 'Energie brute'),
(30, 'Fleur solaire', 1, 18, 'fire', 'alchemy/sun_flower.png', 3, 'Puissance rapide'),
(31, 'Soufre ancien', 2, 26, 'fire', 'alchemy/ancient_sulfur.png', 3, 'Feu extremement puissant'),
(32, 'Plume de vent', 1, 14, 'wind', 'alchemy/wind_feather.png', 3, 'Vitesse'),
(33, 'Herbe sifflante', 1, 16, 'wind', 'alchemy/whistling_grass.png', 3, 'Mobilite accrue'),
(34, 'Essence d ouragan', 2, 24, 'wind', 'alchemy/hurricane_essence.png', 3, 'Puissance aerienne elevee'),
(35, 'Pierre brute', 3, 18, 'earth', 'alchemy/raw_stone.png', 3, 'Defense solide'),
(36, 'Racine ancienne', 2, 20, 'earth', 'alchemy/ancient_root.png', 3, 'Stabilite naturelle'),
(37, 'Argile sacree', 2, 22, 'earth', 'alchemy/sacred_clay.png', 3, 'Craft et transformation'),
(38, 'Etincelle', 1, 17, 'lightning', 'alchemy/spark.png', 3, 'Instable mais utile'),
(39, 'Cristal electrique', 2, 25, 'lightning', 'alchemy/electric_crystal.png', 3, 'Tres puissant'),
(40, 'Plante ionisee', 1, 19, 'lightning', 'alchemy/ionized_plant.png', 3, 'Rare et instable'),
(41, 'Fragment d ame', 1, 30, 'soul', 'alchemy/soul_fragment.png', 3, 'Ultra rare et puissant'),
(42, 'Souffle spirituel', 2, 28, 'soul', 'alchemy/spirit_breath.png', 3, 'Support global'),
(43, 'Fleur spectrale', 1, 26, 'soul', 'alchemy/spectral_flower.png', 3, 'Combo universel'),
(44, 'Potion de soin', 1, 22, 'potion', 'potion/heal.png', 3, 'Restaure l energie vitale'),
(45, 'Potion de stabilite', 2, 26, 'potion', 'potion/stability.png', 3, 'Neutralise les effets instables'),
(46, 'Potion de puissance', 1, 30, 'potion', 'potion/power.png', 3, 'Augmente fortement la valeur des autres objets');