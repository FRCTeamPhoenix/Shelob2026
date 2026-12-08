// Copyright (c) 2026 Team 2342
// https://github.com/FRCTeamPhoenix
//
// This source code is licensed under the MIT License.
// See the LICENSE file in the root directory of this project.

package org.team2342.frc;

import edu.wpi.first.wpilibj.Alert;
import edu.wpi.first.wpilibj.Alert.AlertType;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import org.team2342.lib.util.EnhancedXboxController;

import com.revrobotics.spark.SparkLowLevel.MotorType;

import edu.wpi.first.wpilibj2.command.button.Trigger;

import org.team2342.frc.Constants.CANConstants;
import org.team2342.frc.Constants.DriveConstants;
import org.team2342.frc.commands.Autos;
import org.team2342.frc.subsystems.Drive;
import org.team2342.frc.subsystems.Intake;
import org.team2342.frc.subsystems.Shooter;
import org.team2342.lib.motors.MotorConfig;
import org.team2342.lib.motors.dumb.DumbMotorIOSparkMax;
import org.team2342.lib.motors.dumb.DumbMotorIOTalonSRX;

/**
 * This class is where the bulk of the robot should be declared. Since Command-based is a
 * "declarative" paradigm, very little robot logic should actually be handled in the {@link Robot}
 * periodic methods (other than the scheduler calls). Instead, the structure of the robot (including
 * subsystems, commands, and trigger mappings) should be declared here.
 */

public class RobotContainer {
  private final Drive drive;
  private final Shooter shooter; //= new Shooter(new DumbMotorIOTalonSRX(5, new MotorConfig()), new DumbMotorIOTalonSRX(6, new MotorConfig().withMotorInverted(true)));
  

  private final EnhancedXboxController driverController =
      new EnhancedXboxController(0, DriveConstants.CONTROLLER_DEADBAND);

  public RobotContainer() {
    drive = new Drive(
      new DumbMotorIOSparkMax(CANConstants.FRONT_LEFT_MOTOR, new MotorConfig(), MotorType.kBrushed), 
      new DumbMotorIOSparkMax(CANConstants.BACK_LEFT_MOTOR, new MotorConfig(), MotorType.kBrushed), 
      new DumbMotorIOSparkMax(CANConstants.FRONT_RIGHT_MOTOR, new MotorConfig(), MotorType.kBrushed), 
      new DumbMotorIOSparkMax(CANConstants.BACK_RIGHT_MOTOR, new MotorConfig(), MotorType.kBrushed));

    shooter = new Shooter(
      new DumbMotorIOSparkMax(CANConstants.SHOOTER_RIGHT_MOTOR, new MotorConfig(), MotorType.kBrushed),
      new DumbMotorIOSparkMax(CANConstants.SHOOTER_LEFT_MOTOR, new MotorConfig().withMotorInverted(true), MotorType.kBrushed)
    );

    configureBindings();
  }

  private void configureBindings() {
    drive.setDefaultCommand(drive.arcadeDriveCommand(() -> driverController.getRightX(), () -> driverController.getLeftY()));
    driverController.rightTrigger().whileTrue(shooter.shoot()).onFalse(shooter.stop());
    // driverController.rightTrigger().whileTrue(shooter.shoot().alongWith(Commands.waitSeconds(1).andThen(intake.in(12)))).onFalse(shooter.stop());
    // driverController.leftTrigger().whileTrue(intake.in(8)).onFalse(intake.stopIntake());
  }

  /**
   * Use this to pass the autonomous command to the main {@link Robot} class.
   *
   * @return the command to run in autonomous
   */
  // public Command getAutonomousCommand() {
  //   // An example command will be run in autonomous
  //   return Autos.autoSequence(drive, shooter, intake);
  // }
}