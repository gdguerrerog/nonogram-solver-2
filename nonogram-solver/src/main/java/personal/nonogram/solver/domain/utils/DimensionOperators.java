/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package personal.nonogram.solver.domain.utils;

import personal.nonogram.solver.domain.operator.ClosedOperator;
import personal.nonogram.solver.domain.operator.Operator;

/**
 *
 * @author German Guerrero at CLEZ
 */
public abstract class DimensionOperators {
    
    public static ClosedOperator<Dimension> AddWidth(int ammount) {
        return (d) -> new Dimension(d.width() + ammount, d.heigh());
    }
    
    public static ClosedOperator<Dimension> AddHeight(int ammount) {
        return (d) -> new Dimension(d.width(), d.heigh() + ammount);
    }
    
    public static Operator<Dimension, Integer> Compare(Dimension other) {
        return (Dimension d) -> (Integer) (d.width() != other.width() ? d.width() - other.width() : d.heigh()!= other.heigh());
    }
}
