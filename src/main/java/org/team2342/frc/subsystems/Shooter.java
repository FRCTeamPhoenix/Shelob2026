// Copyright (c) 2025 Team 2342
// https://github.com/FRCTeamPhoenix
//
// This source code is licensed under the MIT License.
// See the LICENSE file in the root directory of this project.

package org.team2342.frc.subsystems;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import org.team2342.lib.motors.dumb.DumbMotorIO;


public class Shooter extends SubsystemBase {
  private final DumbMotorIO motorRight;
  private final DumbMotorIO motorLeft;



  public Shooter(DumbMotorIO motorRight, DumbMotorIO motorLeft) {
    this.motorRight = motorRight;
    this.motorLeft = motorLeft;

    setName("Shooter");
    setDefaultCommand(
        run(
            () -> {
              motorRight.runVoltage(0.0);
              motorLeft.runVoltage(0.0);
            }));
  }

  public Command shoot() {
    return run(() -> {
          motorRight.runVoltage(12.0);
          motorLeft.runVoltage(12.0);
        })
        .withName("Shoot");
  }

  public Command stop() {
    return runOnce(
            () -> {
              motorRight.runVoltage(0.0);
              motorLeft.runVoltage(0.0);
            })
        .withName("Shooter stop");
  }
}