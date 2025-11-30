package com.example.tiendasdecdiz.model

fun getTiendas(): List<Tienda> {
    return listOf(
        Tienda(
            nombre = "La Clandestina Libros",
            calle = "Calle José del Toro, 23",
            productoPrincipal = "Libros de segunda mano",
            latitud = 36.530632,
            longitud = -6.292636,
            descripcion = "Una librería con encanto en el corazón de Cádiz, especializada en libros de ocasión y curiosidades literarias.",
            oferta = true,
            foto = "https://imagecdn.123inventatuweb.com/82/b0/82b075e0-2ae4-4750-a8fb-0f97e28e14e0.jpg"
        ),
        Tienda(
            nombre = "El Populo",
            calle = "Calle Mesón, 1",
            productoPrincipal = "Tapas y vinos de la tierra",
            latitud = 36.529859,
            longitud = -6.295982,
            descripcion = "Bar de tapas tradicional con una amplia selección de vinos de Jerez y productos locales.",
            oferta = false,
            foto = "https://i.blogs.es/6e2ac4/gorrioncadizexterior/650_1200.jpeg"
        ),
        Tienda(
            nombre = "Ultramarinos El Veedor",
            calle = "Calle Veedor, 10",
            productoPrincipal = "Productos gourmet y conservas",
            latitud = 36.533284,
            longitud = -6.297491,
            descripcion = "Tienda de ultramarinos con solera que ofrece una cuidada selección de productos gourmet, chacinas y conservas de Barbate.",
            oferta = true,
            foto = "https://www.codigotravel.com/wp-content/uploads/2022/11/ultramarinos-bar-el-veedor.jpg"
        ),
        Tienda(
            nombre = "Artesanía de Cádiz",
            calle = "Calle Pelota, 11",
            productoPrincipal = "Cerámica y artículos de piel",
            latitud = 36.529241,
            longitud = -6.293623,
            descripcion = "Tienda de artesanía local donde encontrarás piezas únicas de cerámica pintada a mano y artículos de marroquinería.",
            oferta = false,
            foto = "https://turismo.cadiz.es/sites/default/files/styles/ancho-800/public/contenido-estatico/artesania%20cadiz%206.jpg?itok=M1MdPUpa"
        ),
        Tienda(
            nombre = "La casa del Tinte",
            calle = "Calle San Francisco, 9",
            productoPrincipal = "Tintes naturales y telas",
            latitud = 36.531825,
            longitud = -6.296494,
            descripcion = "Tienda especializada en tintes naturales para tejidos, lanas y todo tipo de fibras. Ofrecen talleres y cursos.",
            oferta = true,
            foto = "https://lacasadeltinte.com/wp-content/uploads/2023/07/Tintes-lacasadeltinte.jpeg"
        ),
        Tienda(
            nombre = "Pastelería La Gloria",
            calle = "Calle Ancha, 1",
            productoPrincipal = "Pasteles y dulces tradicionales",
            latitud = 36.532456,
            longitud = -6.298878,
            descripcion = "Pastelería histórica de Cádiz famosa por sus pestiños, tortas de aceite y otros dulces típicos de la región.",
            oferta = false,
            foto = "https://dynamic-media-cdn.tripadvisor.com/media/photo-o/21/8a/56/ff/pasteleria-la-gloria.jpg?w=900&h=500&s=1"
        )
    )
}
