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
public abstract class LocationOperators {
    
    public static ClosedOperator<Location> AddX(int ammount) {
        return (l) -> new Location(l.x() + ammount, l.y());
    }
    
    public static ClosedOperator<Location> AddY(int ammount) {
        return (l) -> new Location(l.x(), l.y() + ammount);
    }
    
    public static Operator<Location, Integer> Compare(Location other) {
        return (Location l) -> (Integer) (l.x() != other.x() ? l.x() - other.x() : l.y()!= other.y());
    }
    
}
