// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

/**
 * The Constants class provides a convenient place for teams to hold robot-wide numerical or boolean
 * constants. This class should not be used for any other purpose. All constants should be declared
 * globally (i.e. public static). Do not put anything functional in this class.
 *
 * <p>It is advised to statically import this class (or one of its inner classes) wherever the
 * constants are needed, to reduce verbosity.
 */
public final class Constants {
  public static int INTAKE_MOTOR_ID = 0 - 9;
  public static double INTAKE_STATOR_LIMIT = 0;
  public static int DRIVE_MOTOR_1_ID = 0;
  public static int DRIVE_MOTOR_2_ID = 2;
  public static int PIVOT_MOTOR_ID = 0 - 9;
  public static double PIVOT_P = 0;
  public static double PIVOT_I = 0;
  public static double PIVOT_D = 0;
  public static double PIVOT_CRUISE_VELOCITY = 0;
  public static double PIVOT_ACCELERATION = 0;
  public static double RIO_SIGNAL_FREQUENCY = 100.0;
}
