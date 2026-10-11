/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.util.ArrayList;
import exceptions.TarefaException;
import model.Tarefa;

/**
 *
 * @author pedro
 */
public class TaskManager {
    private ArrayList<Tarefa> tarefas;
    
    public TaskManager() {
        tarefas = new ArrayList<>();
    }
    
    public void adicionarTarefa(Tarefa tarefa) {
        tarefas.add(tarefa);
        
        System.out.println("Tarefa adicionada com sucesso!");
    }
    
    public void listarTarefas() {
        if(tarefas.isEmpty()) {
            System.out.println("Nenhuma tarefa cadastrada.");
        } else {
            for(Tarefa tarefa : tarefas) {
                System.out.println(tarefa);
            }
        }
    }
    
    public void concluirTarefa(int id) throws TarefaException {
        for(Tarefa tarefa : tarefas) {
            if(tarefa.getId() == id) {
                tarefa.setConcluida(true);
                
                System.out.println("Tarefa ID " + id + " concluída!");
                return;
            }
        }
       
        throw new TarefaException("Tarefa com ID " + id + " não encontrada.");
    }
    
    public void removerTarefa(int id) throws TarefaException {
        Tarefa tarefaRemover = null;
        
        for(Tarefa tarefa : tarefas) {
            if(tarefa.getId() == id) {
                
                tarefaRemover = tarefa;
                break;
               
            }
        }
        
        if(tarefaRemover != null) {
            tarefas.remove(tarefaRemover);
            
            System.out.println("Tarefa ID " + id + " removida!");
        } else {
            throw new TarefaException("Tarefa com ID " + id + " não encontrada");
        }
    }
}
