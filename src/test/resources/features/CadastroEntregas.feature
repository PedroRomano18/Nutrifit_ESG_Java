# language: pt
Funcionalidade: Gerenciamento de Entregas - API NutriFit ESG
  Como usuário da API NutriFit
  Quero gerenciar registros de entregas sustentáveis
  Para garantir rastreabilidade e conformidade com os pilares ESG

  # =============================================
  # CENÁRIO 1 — Caminho feliz: cadastro com sucesso
  # =============================================
  Cenário: Cadastro bem-sucedido de entrega sustentável
    Dado que eu tenha os seguintes dados da entrega:
      | campo          | valor        |
      | numeroPedido   | 1            |
      | nomeEntregador | Ana Silva    |
      | statusEntrega  | EM_SEPARACAO |
      | dataEntrega    | 2024-08-22   |
    Quando eu enviar a requisição para o endpoint "/entregas" de cadastro de entregas
    Então o status code da resposta deve ser 201
    E o corpo da resposta deve conter o campo "statusEntrega" com o valor "EM_SEPARACAO"
    E o corpo da resposta deve ser válido conforme o schema "entrega-schema.json"

  # =============================================
  # CENÁRIO 2 — Caminho feliz: listagem de entregas
  # =============================================
  Cenário: Listagem de todas as entregas cadastradas
    Quando eu enviar uma requisição GET para o endpoint "/entregas"
    Então o status code da resposta deve ser 200
    E o corpo da resposta deve ser uma lista
    E o corpo da resposta deve ser válido conforme o schema "entrega-lista-schema.json"

  # =============================================
  # CENÁRIO 3 — Caminho negativo: dados inválidos
  # =============================================
  Cenário: Tentativa de cadastro com dados obrigatórios ausentes
    Dado que eu tenha os seguintes dados da entrega:
      | campo          | valor |
      | numeroPedido   | 0     |
      | nomeEntregador |       |
      | statusEntrega  |       |
      | dataEntrega    |       |
    Quando eu enviar a requisição para o endpoint "/entregas" de cadastro de entregas
    Então o status code da resposta deve ser 400

  # =============================================
  # CENÁRIO 4 — Caminho negativo: entrega inexistente
  # =============================================
  Cenário: Exclusão de entrega com ID inexistente
    Quando eu enviar uma requisição DELETE para o endpoint "/entregas" com id 9999
    Então o status code da resposta deve ser 404

  # =============================================
  # CENÁRIO 5 — Caminho feliz: atualização de entrega
  # =============================================
  Cenário: Atualização de entrega com sucesso
    Dado que eu tenha os seguintes dados da entrega:
      | campo          | valor        |
      | numeroPedido   | 2            |
      | nomeEntregador | Carlos Silva |
      | statusEntrega  | EM_TRANSITO  |
      | dataEntrega    | 2024-08-25   |
    Quando eu enviar uma requisição PUT para o endpoint "/entregas" com id 1
    Então o status code da resposta deve ser 200
    E o corpo da resposta deve conter o campo "statusEntrega" com o valor "EM_TRANSITO"