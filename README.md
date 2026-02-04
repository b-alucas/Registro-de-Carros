# Registro-de-Carros
Crud simples utilizando Spring Boot. Neste projeto, é possível criar, listar, editar e apagar veículos.

Minha primeira aplicação web usando Spring Boot. Aqui, pude colocar em prática os conceitos básicos desse framework incrível.

Nesse projeto você encontra:

Package .model -> diretório para as classes "Entidade" (Carro, Marca, Proprietário), que serão tabelas no banco de dados. Essas classes possuem um relacionamento entre si, ou seja, um objeto Carro possui apenas um objeto Marca correspondente, mas pode ter inúmeros objetos do tipo Proprietário. Para essa relação, usei as anotações @OneToMany, @ManyToOne e @ManyToMany, do Spring Boot.

Package .repository -> diretório para a interface CarroRepository que herda de JpaRepository, fundamental para facilitar na criação do CRUD.

Package .service -> diretório para a classe CarroService, onde através de uma requisição do controller, buscamos ou enviamos dados para o repositório.

Package .controller -> diretório para a classe CarroRepository, responsável pelo mapeamento dos end points e que recebe as requisições Http e envia para o service manipular.
