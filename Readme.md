## back-end
###  multi_camadas(mais de um varias)



``` 
Feito para distribuir as responsabilidades do back-end

Controller(controlador basicamente a cabeça do back)

Model(Modelo de entidade no banco de dados usado no codigo)

Services(Regras de negócios basicamente a logica do back)

Repository(Camada de conversa direta com o banco de dados)

DTO("Data Transfer Object" Serve para transportar dados sem "interagir com o model" Controller>Services)
``` 

//


//

//
```Markdown
(Client) --> [Controller] --> [Services] --> [Repository]
``` 

### Forma que fica o POST Insomnia 

```
{
	"nome":"Antonio",
	"dataNascimento":"2005-10-10",
	"email":"Agelo@gmail.com",
	"senha":"123456"
} 
``` 
