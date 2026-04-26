### Respostas

## a) Página inicial (/)

- Controller: Criado o HomeController com a anotação @Controller.
- Rota: Mapeada para a raiz (/) usando @GetMapping("/").
- View: Retorna o arquivo home.html em src/main/resources/templates/.
- Teste: Página exibida corretamente em http://localhost:8080/.

## b) Tratamento de erro 404

- Funcionalidade: Personalização da página de "Página não encontrada".
- Localização: Arquivo criado em src/main/resources/templates/error/404.html.
- Teste: Ao acessar uma rota inexistente, a aplicação exibe a página personalizada automaticamente.

## c) Ciclo de vida de um Controller
### Descrição: Implementação de métodos anotados com @PostConstruct e @PreDestroy para monitorar a criação e destruição do componente.
### Respostas das observações:

- i) Quantas vezes apareceu a mensagem "Chamou o método init"?
-- R: Apenas 1 vez, durante a inicialização da aplicação.

- ii) Quantas vezes apareceu a mensagem "Chamou o método service"?
-- R: Aparece a cada vez que a rota /lifecycle é requisitada.

- iii) Quantas vezes apareceu a mensagem "Chamou o método destroy"?
-- R: Apenas 1 vez, no momento em que o servidor é encerrado.

- iv) Atualizando o navegador (F5), existe algum efeito?
-- R: Sim, cada atualização dispara uma nova execução do método mapeado com @GetMapping, registrando novamente o "service" no console.

## d) Contador de acessos
### Descrição: Implementação de um atributo de classe para contar o número de requisições à rota /contador.

- i) Em quais situações isso pode ser útil?
--R: Para criar contadores gerais (ex: total de visitas do site) ou compartilhar dados simples entre todos os usuários.

- ii) Essa abordagem é adequada para múltiplos usuários?
-- R: Não. Como a variável é a mesma para todo mundo, o acesso de um usuário interfere no do outro. Se muitos acessarem ao mesmo tempo, a contagem pode "bugar" (erro de concorrência).

- iii) Por que o conceito de Thread Safe é importante?
-- R: Porque aplicações web lidam com várias requisições simultâneas (threads). Se o código não for "Thread Safe", os dados podem ser corrompidos ou usuários podem visualizar informações uns dos outros por acidente.

  
