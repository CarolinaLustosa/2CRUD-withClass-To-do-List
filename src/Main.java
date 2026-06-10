import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args){
        final Scanner scanner = new Scanner(System.in);
        int opcao = 1;
        System.out.println("Vamos iniciar sua To-do List:");
        final ArrayList<Tarefa> tarefas = new ArrayList<>();
        final ArrayList<Tarefa> concluir = new ArrayList<>();
        final ArrayList<Tarefa> remover = new ArrayList<>();
        while (opcao != 0){
            System.out.println("1 - Adicionar tarefa.");
            System.out.println("2 - Listar tarefas.");
            System.out.println("3 - Concluir tarefa.");
            System.out.println("4 - Remover tarefa.");
            System.out.println("0 - Sair.");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao){
                case 1:
                    System.out.println("Digite a tarefa:");
                    String descricao = scanner.nextLine();
                    tarefas.add(new Tarefa(descricao));
                    break;
                case 2:
                    if (tarefas.isEmpty()){
                        System.out.println("Nenhuma tarefa cadastrada.");
                    } else {
                        for (int i = 0; i < tarefas.size(); i++) {
                            System.out.println((i + 1) + " - " + tarefas.get(i).getDescricao());
                        }
                    }
                    break;
                case 3:
                    for (int i = 0; i < tarefas.size(); i++) {
                        System.out.println((i + 1) + " - " + tarefas.get(i).getDescricao());
                    }
                    int indice = scanner.nextInt() - 1;
                    Tarefa tarefa = tarefas.get(indice);
                    if (!tarefa.isConcluida()){
                        tarefa.concluir();
                        concluir.add(tarefa);
                        System.out.println("Tarefa concluida com sucesso.");
                    } else {
                        System.out.println("Essa tarefa ja foi concluida.");
                    }
                    break;
                case 4:
                    for (int i = 0; i < tarefas.size(); i++) {
                        System.out.println((i + 1) + " - " + tarefas.get(i).getDescricao());
                    }
                    int indice2 = scanner.nextInt() - 1;
                    if (indice2 >= 0 && indice2 < tarefas.size()){
                        Tarefa removida = tarefas.remove(indice2);
                        System.out.println("Tarefa removida com sucesso.");
                        remover.add(removida);
                    } else {
                        System.out.println("Indice invalido.");
                    }
                    break;
                case 0:
                    System.out.println("Saindo.");
                    break;
                default:
                    System.out.println("Numero invalido.");
                    break;
            }
        }
        System.out.println("A quantidade de tarefas atuais e: " + tarefas.size());
        System.out.println("Lista de tarefas:");
        for (int i = 0; i < tarefas.size(); i++) {
            Tarefa tarefa = tarefas.get(i);
            String status;
            if (tarefa.isConcluida()){
                status = "[ok]";
            } else {
                status = "[ ]";
            }
            System.out.println((i + 1) + " " + status + " " + tarefa.getDescricao());
        }
        System.out.println("Tarefas concluidas:");
        for (int i = 0; i < concluir.size(); i++){
            System.out.println((i + 1) + " - " + concluir.get(i).getDescricao());
        }
        System.out.println("Tarefas removidas:");
        for (int i = 0; i < remover.size(); i++){
            System.out.println((i + 1) + " - " + remover.get(i).getDescricao());
        }
    }
}
