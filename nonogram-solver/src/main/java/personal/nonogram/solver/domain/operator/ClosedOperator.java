/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package personal.nonogram.solver.domain.operator;

/**
 *
 * @author German Guerrero at CLEZ
 */
@FunctionalInterface
public interface ClosedOperator<T extends Operable<T>> extends Operator<T, T> {
    
}
