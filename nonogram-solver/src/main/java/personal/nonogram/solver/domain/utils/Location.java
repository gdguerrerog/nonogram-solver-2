/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package personal.nonogram.solver.domain.utils;

import lombok.RequiredArgsConstructor;
import personal.nonogram.solver.domain.operator.Operable;

/**
 *
 * @author German Guerrero at CLEZ
 */
@RequiredArgsConstructor()
public class Location implements Operable<Location> {
    private final short x;    
    private final short y; 
    
    public short x() { return x; }
    public short y() { return y; }

}
