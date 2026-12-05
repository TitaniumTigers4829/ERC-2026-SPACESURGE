// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj.smartdashboard.SendableChooser;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import edu.wpi.first.wpilibj2.command.button.Trigger;
import frc.robot.commands.DriveCommand;
import frc.robot.commands.IntakeCommand;
import frc.robot.commands.PivotCommand;
import frc.robot.commands.ShootCommand;
import frc.robot.subsystems.DriveSubsystem;
import frc.robot.subsystems.IntakeSubsystem;
import frc.robot.subsystems.PivotSubsystem;

/**
 * This class is where the bulk of the robot should be declared. Since Command-based is a
 * "declarative" paradigm, very little robot logic should actually be handled in the {@link Robot}
 * periodic methods (other than the scheduler calls). Instead, the structure of the robot (including
 * subsystems, commands, and trigger mappings) should be declared here.
 */
public class RobotContainer {
  public final IntakeSubsystem intakeSubsystem = new IntakeSubsystem();
  public final PivotSubsystem pivotSubsystem = new PivotSubsystem();
  private final CommandXboxController driverController = new CommandXboxController(0);
  // The robot's subsystems and commands are defined here...
  private final DriveSubsystem driveSubsystem = new DriveSubsystem();
  private final SendableChooser<Command> autoChooser = new SendableChooser<>();

  /** The container for the robot. Contains subsystems, OI devices, and commands. */
  public RobotContainer() {
    // Configure the trigger bindings
    configureBindings();
    configureAutos();
  }

  /**
   * Use this method to define your trigger->command mappings. Triggers can be created via the
   * {@link Trigger#Trigger(java.util.function.BooleanSupplier)} constructor with an arbitrary
   * predicate, or via the named factories in {@link
   * edu.wpi.first.wpilibj2.command.button.CommandGenericHID}'s subclasses for {@link
   * CommandXboxController Xbox}/{@link edu.wpi.first.wpilibj2.command.button.CommandPS4Controller
   * PS4} controllers or {@link edu.wpi.first.wpilibj2.command.button.CommandJoystick Flight
   * joysticks}.
   */
  private void configureBindings() {
    // Schedule `ExampleCommand` when `exampleCondition` changes to `true`
    driverController.rightBumper().whileTrue(new IntakeCommand());
    Command driveCommand =
        new DriveCommand(
            driveSubsystem,
            () -> -driverController.getLeftY(),
            () -> -driverController.getRightY());
    driveSubsystem.setDefaultCommand(driveCommand);
    driverController.povUp().whileTrue(new PivotCommand(pivotSubsystem, Math.PI / 2));
    driverController.povDown().whileTrue(new PivotCommand(pivotSubsystem, 0));

    driverController.x().whileTrue(new ShootCommand());
  }

  /** Registers autonomous routines on the dashboard chooser. */
  private void configureAutos() {
    autoChooser.setDefaultOption(
        "Auto", Autos.Auto(driveSubsystem, pivotSubsystem, intakeSubsystem));
    autoChooser.addOption("Do Nothing", Autos.doNothingAuto());
    // Add more autonomous options here:
    // autoChooser.addOption("My New Auto", Autos.myNewAuto(driveSubsystem, pivotSubsystem,
    // intakeSubsystem));

    SmartDashboard.putData("Auto Chooser", autoChooser);
  }

  /**
   * Use this to pass the autonomous command to the main {@link Robot} class.
   *
   * @return the command to run in autonomous
   */
  public Command getAutonomousCommand() {
    return autoChooser.getSelected();
  }
  // Simple JoystickUtil helper to avoid unresolved reference to JoystickUtil
  // Provides minimal implementations used in this file.

}
