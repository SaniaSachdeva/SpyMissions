/*
 * Author: Sania Sachdeva
 * Program: PROG32758 – Java Enterprise
 * Assignment: Assignment 3 – Spy Mission Management App
 * Date: 5th november 2025
 */

package ca.sheridancollege.sania.beans;
import lombok.Data;

@Data
public class Mission {
    private int id;
    private String title;
    private String gadget1;
    private String gadget2;
    private String agent;
    public final String[] agents = {"Johnny English", "Natasha Romanova", "Austin Powers"};
}