// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.ctre.phoenix6.StatusSignal;
import com.ctre.phoenix6.configs.TalonFXSConfiguration;
import com.ctre.phoenix6.controls.MotionMagicVoltage;
import com.ctre.phoenix6.hardware.TalonFXS;
import edu.wpi.first.math.util.Units;
import edu.wpi.first.units.measure.Angle;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;

public class PivotSubsystem extends SubsystemBase {
  /** Creates a new PivotSubsystem. */
  public TalonFXS pivotMotor;

  // public PIDController pidController = new PIDController(Constants.PIVOT_P, Constants.PIVOT_I,
  // Constants.PIVOT_D);

  public MotionMagicVoltage requestVoltage = new MotionMagicVoltage(0.0);
  public StatusSignal<Angle> angle;
  public TalonFXSConfiguration pivotConfig = new TalonFXSConfiguration();

  public PivotSubsystem() {
    pivotConfig.Slot0.kP = Constants.PIVOT_P;
    pivotConfig.Slot0.kI = Constants.PIVOT_I;
    pivotConfig.Slot0.kD = Constants.PIVOT_D;
    pivotConfig.MotionMagic.MotionMagicCruiseVelocity = Constants.PIVOT_CRUISE_VELOCITY;
    pivotConfig.MotionMagic.MotionMagicAcceleration = Constants.PIVOT_ACCELERATION;
    pivotMotor = new TalonFXS(Constants.PIVOT_MOTOR_ID);
    pivotMotor.getConfigurator().apply(pivotConfig);
    angle = pivotMotor.getPosition();

    angle.setUpdateFrequency(100);
  }

  public void pivotCommand(double targetAngleRadians) {
    pivotMotor.setControl(
        requestVoltage.withPosition(Units.radiansToRotations(targetAngleRadians)));
    SmartDashboard.putNumber("Pivot Angle", Units.rotationsToRadians(angle.getValueAsDouble()));
    SmartDashboard.putNumber("Target Angle", targetAngleRadians);
  }
}
