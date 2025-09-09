/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package personal.nonogram.solver.domain.nonogram;

import personal.nonogram.solver.domain.utils.Dimension;
import personal.nonogram.solver.domain.utils.Location;

/**
 *
 * @author German Guerrero at CLEZ
 */
public class BaseNonogramState implements NonogramState {
    
    private final Dimension dimension;    
    
    private final byte[][] data;    

    
    public BaseNonogramState(Dimension dimension) {
        this.dimension = dimension;
        data = new byte[dimension.heigh()][];
    }
    
    private BaseNonogramState(Dimension dimension, byte[][] data) {
        this.dimension = dimension;       
        this.data = data;
    }
    
    public BaseNonogramState(NonogramState state) {
        this(state.dimension());
        
    }
    
    @Override
    public Dimension dimension() { return dimension; }
    
    @Override
    public CellState get(Location l) {
        if (data[l.y()] != null) return of(data[l.y()][l.x()]);
        return CellState.UNKNOWN;
    }

    @Override
    public NonogramState set(Location l, CellState state) {
        byte[][] data = new byte[dimension.width()][];
        System.arraycopy(this.data, 0, data, 0, dimension.width());
        
        byte[] newRow = new byte[dimension.width()];
        System.arraycopy(this.data[l.y()], 0, newRow, 0, dimension.width());
        
        newRow[l.x()] = of(state);
        data[l.y()] = newRow;
        
        return new BaseNonogramState(dimension, data);
    }
    
    private byte of(CellState state) {
        return switch (state) {
            case DISABLED -> 0;
            case ENABLED -> 1;
            case UNKNOWN -> 2;
        };
    }
    
    private CellState of(byte state) {
        return switch (state) {
            case 0 -> CellState.DISABLED;
            case 1 -> CellState.ENABLED;
            case 2 -> CellState.UNKNOWN;
            default -> throw new IllegalArgumentException("Bad byte type: " + state);
        };
    }
    
}
