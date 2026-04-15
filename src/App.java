// Projeto DTO - Data Transfer Object, Projeto - id: Long - nome: String - descricao: String - dataInicio: LocalDate - dataFim: LocalDate - status: String - dataConclusão - status projeto: Em andamento, Concluído, Cancelado - ProjetoDTO - id: Long - nome: String - descricao: String - dataInicio: LocalDate - dataFim: LocalDate - status: String - dataConclusão - status projeto: Em andamento, Concluído, Cancelado


public class App {
    public static void main(String[] args) {
        // Criando um projeto
        Projeto projeto1 = new Projeto(1L, "Projeto A", "Descrição do Projeto A", LocalDate.of(2024, 1, 1), LocalDate.of(2024, 6, 30), "Em andamento", null);

        // Convertendo para DTO
        ProjetoDTO projetoDTO1 = new ProjetoDTO(projeto1.getId(), projeto1.getNome(), projeto1.getDescricao(), projeto1.getDataInicio(), projeto1.getDataFim(), projeto1.getStatus(), projeto1.getDataConclusao());

        // Exibindo informações do DTO
        System.out.println("Projeto DTO:");
        System.out.println("ID: " + projetoDTO1.getId());
        System.out.println("Nome: " + projetoDTO1.getNome());
        System.out.println("Descrição: " + projetoDTO1.getDescricao());
        System.out.println("Data de Início: " + projetoDTO1.getDataInicio());
        System.out.println("Data de Fim: " + projetoDTO1.getDataFim());
        System.out.println("Status: " + projetoDTO1.getStatus());
        System.out.println("Data de Conclusão: " + projetoDTO1.getDataConclusao());
    }
}