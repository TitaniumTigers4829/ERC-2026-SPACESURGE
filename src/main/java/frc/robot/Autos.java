// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import frc.robot.subsystems.DriveSubsystem;
import frc.robot.subsystems.IntakeSubsystem;
import frc.robot.subsystems.PivotSubsystem;

public final class Autos {
  /** Does nothing during autonomous. */
  public static Command doNothingAuto() {
    return Commands.none();
  }

  public static Command Auto(
      DriveSubsystem drive, PivotSubsystem pivot, IntakeSubsystem intake) {
    return Commands.sequence(
        driveForTime(drive, 0.5, 0.5, 1.5),
  }

  private static Command driveForTime(
      DriveSubsystem drive, double leftSpeed, double rightSpeed, double seconds) {
    return Commands.runEnd(() -> drive.Drive(leftSpeed, rightSpeed), () -> drive.Drive(0, 0), drive)
        .withTimeout(seconds);
  }
  private Autos() {
    throw new UnsupportedOperationException("This is a utility class!");
  }
}
