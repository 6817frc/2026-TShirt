package frc.robot.subsystems;

import edu.wpi.first.wpilibj.motorcontrol.Spark;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.Ports;

public class Drivetrain extends SubsystemBase {
    private final Spark frontLeftMotor = new Spark(Ports.PWM.FRONT_LEFT_DRIVE);
    private final Spark backLeftMotor = new Spark(Ports.PWM.BACK_LEFT_DRIVE);
    private final Spark frontRightMotor = new Spark(Ports.PWM.FRONT_RIGHT_DRIVE);
    private final Spark backRightMotor = new Spark(Ports.PWM.BACK_RIGHT_DRIVE);

    public Drivetrain() {
        frontRightMotor.setInverted(true);
        backRightMotor.setInverted(true);
    }

    public void setPower(double leftPower, double rightPower) {
        frontLeftMotor.set(leftPower);
        backLeftMotor.set(leftPower);
        frontRightMotor.set(rightPower);
        backRightMotor.set(rightPower);
    }
}
