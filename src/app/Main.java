/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app;

import controller.TaskManager;
import exceptions.TarefaException;
import java.util.InputMismatchException;
import java.util.Scanner;
import model.Tarefa;
import model.TarefaPrioritaria;

/**
 *
 * @author pedro
 */
public class Main {
    public static void main(String[] args) {
        
        TaskManager manager = new TaskManager();
        
        Scanner scanner = new Scanner(System.in);
        
        int opcao;
        
        while(true) {
            try {
                System.out.println("====== GERENCIAMENTO DE TAREFAS =====");
                System.out.println("1. Criar nova tarefa");
                System.out.println("2. Listar tarefas");
                System.out.println("3. Marcar tarefa como concluída");
                System.out.println("4. Remover tarefa");
                System.out.println("5. Sair");
                System.out.print("Escolha uma opção: ");
            
                opcao = scanner.nextInt();
                scanner.nextLine();
            
                switch(opcao) {
                    case 1:
                        System.out.println("Digite o ID da tarefa: ");
                        int id = scanner.nextInt();
                    
                        scanner.nextLine();
                    
                        System.out.print("Digite o título da tarefa: ");
                        String titulo = scanner.nextLine();
                    
                        System.out.print("Digite a descrição da tarefa: ");
                        String descricao = scanner.nextLine();
                        
                        System.out.print("A tarefa é prioritária? (S/N): ");
                        String tipo = scanner.nextLine().trim();
                        
                        if(tipo.equalsIgnoreCase("S")) {
                            System.out.print("Digite o nível de prioridade (Alta/Média/Baixa): ");
                            String prioridade = scanner.nextLine();
                            manager.adicionarTarefa(new TarefaPrioritaria(id, titulo, descricao, prioridade));
                        } else {
                            manager.adicionarTarefa(new Tarefa(id, titulo, descricao));
                        }
                    break;
                
                    case 2:
                        System.out.println("Listando tarefas...");

                        manager.listarTarefas();
                    break;

                    case 3:
                        System.out.println("Digite o ID da tarefa que deseja concluir: ");
                        int idConcluir = scanner.nextInt();

                        manager.concluirTarefa(idConcluir);
                    break;

                    case 4:
                        System.out.println("Digite o ID da tarefa que deseja remover: ");
                        int idRemover = scanner.nextInt();

                        manager.removerTarefa(idRemover);
                    break;

                    case 5:
                        System.out.println("Saindo do sistema...");

                        scanner.close();

                        System.exit(0);
                    break;

                default:
                        System.out.println("Opção inválida! Escolha um número de 1 a 5.");
                    break;
                }
            } catch(InputMismatchException e) {
                System.out.println("Erro: Entrada inválida.");
                scanner.nextLine();
            } catch(TarefaException e) {
                System.out.println("Erro de Operação: " + e.getMessage());
            }
        }
    }
}
