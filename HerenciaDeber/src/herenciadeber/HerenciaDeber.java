/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package herenciadeber;

/**
 *
 * @author Bryan Zambrano
 */
public class HerenciaDeber {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
    System.out.println("Practicas Laborales");
    Persona mipersona=new Persona("Abigail",23,"Negocios Internacionales","Ponceano Alto");
    Estudiantes miestudiante=new Estudiantes("Pamela",21,"Medicina","San Carlos",450.0,"000000000");
    Extra miextra=new Extra("Carlos",20,"Computacion","Tumbaco",5);
    System.out.println("Estudiante 1:\n"+mipersona.getAtributos());
    System.out.println("Estudiante 2:\n"+miestudiante.getAtributos());
    System.out.println("Estudiante 3:\n"+miextra.getAtributos());
    }
    
}
