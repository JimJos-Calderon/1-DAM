crate table usuario(
    id int primary key auto_increment,
    nombre varchar(20) not null,
    edad int,
    email varchar (255)
    nombreMascota varchar(20)
);

insert into usuario (nombre, edad, email, nombreMascota)
values
('Ana',22,'ana@gmail.com')
('Paula',13,'paula@gmail.com')