$(function () {
	var splashes = [
		"This is mega game about mega cats!",
		"Этот мир захватят коты!",
    "Унылый серый город и красные коты",
    "Да прибудет с тобой сила!",
    "Кооо-тыыы! :3",
    "01000011 01000001 01010100 01010011",
    "Да прибудет с тобой кот",
    "Подчинитесь котам, людишки!",
    "За тобой прийдут коты"
	];
	$("#splash").html(
		$("#splash")
			.html()
			.replace("{splash text}", splashes[Math.floor(Math.random() * splashes.length)])
	);
});
