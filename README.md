# ConsultNutri - Sistema de Agendamento 

##  Status do Projeto
 Em desenvolvimento 

##  Tecnologias Aplicadas
* **Linguagem de Programação:** Java (JDK)
* **Interface Gráfica:** Java Swing (desenvolvida no Apache NetBeans)
* **Banco de Dados:** MySQL
* **Conectividade com Banco:** JDBC (`mysql-connector-j`)
* **Versionamento:** Git e GitHub

##  Time de Desenvolvedores
* Cleide de Araújo Rocha

##  Objetivo do Software
O **ConsultNutri** é um sistema desktop desenvolvido para informatizar e otimizar a rotina de clínicas e consultórios de nutrição. O software tem como objetivo centralizar o cadastro de pacientes e profissionais, além de facilitar o controle, agendamento e acompanhamento de consultas nutricionais, substituindo controles manuais por uma base de dados segura e organizada.

##  Funcionalidades do Sistema (Requisitos)
* **Controle de Acesso:** Tela de login e gerenciamento de usuários (`Usuario`).
* **Gestão de Pacientes:** Cadastro, consulta, edição e listagem de pacientes (`TelaPaciente`).
* **Gestão de Nutricionistas:** Cadastro e controle dos profissionais responsáveis pelos atendimentos (`Nutricionista`).
* **Agendamento de Consultas:** Marcação de novas consultas vinculando paciente, nutricionista, data e horário (`TelaCadastroConsulta` e `TelaAgendamento`).
* **Visualização e Detalhamento:** Consulta de agendamentos realizados e visualização de detalhes específicos do atendimento (`DetalheConsulta`).
* **Cancelamento/Exclusão:** Remoção ou cancelamento de consultas agendadas no sistema (`ExcluirConsulta`).
