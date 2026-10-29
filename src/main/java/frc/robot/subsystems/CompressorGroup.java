package frc.robot.subsystems;

import java.util.HashMap;
import java.util.Map;

import edu.wpi.first.wpilibj.Compressor;
import edu.wpi.first.wpilibj.PneumaticsModuleType;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class CompressorGroup extends SubsystemBase{
    private final Compressor[] compressors;
    private final Map<Integer, Integer> canToIndex = new HashMap<Integer, Integer>();

    public CompressorGroup(PneumaticsModuleType moduleType, int[] canIds) {
        compressors = new Compressor[canIds.length];

        for (int i = 0; i < canIds.length; i++) {
            compressors[i] = new Compressor(canIds[i], moduleType);
            canToIndex.put(canIds[i], i);
        }
    }

    /**
     * Returns the index in the compressor array for the compressor with the specified canId.
     * If the compressor array doesn't contain the specified canId, it returns null
     * @param canId
     * @return integer index in the compressor array
     */
    public int getIndexByCan(int canId) {
        return canToIndex.get(canId);
    }

    /**
     * Returns the compressor object at the specified index in the compressor array.
     * If the index is out of bounds, it will throw an error
     * @param index
     * @return compressor object
     */
    public Compressor getCompressorByIndex(int index) {
        return compressors[index];
    }

    /**
     * Returns the compressor object based on the specified canId
     * If the compressor array doesn't contain the specified canId, it will throw an error
     * @param index
     * @return compressor object
     */
    public Compressor getCompressorByCan(int canId) {
        return compressors[canToIndex.get(canId)];
    }
}
