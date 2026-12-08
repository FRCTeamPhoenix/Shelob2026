// Copyright (c) 2026 Team 2342
// https://github.com/FRCTeamPhoenix
//
// This source code is licensed under the MIT License.
// See the LICENSE file in the root directory of this project.

package org.team2342.frc.subsystems;

import org.team2342.lib.motors.dumb.DumbMotorIO;

import edu.wpi.first.math.MathUtil;
import edu.wpi.first.units.measure.Voltage;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Intake extends SubsystemBase {
    private final DumbMotorIO motor;

    public Intake(DumbMotorIO motor) {
        this.motor = motor;

        setDefaultCommand(intakeCommand(0.0));
    }

    public void runIntake(double voltage){
        voltage = MathUtil.clamp(voltage, -12, 12);
        motor.runVoltage(voltage);
    }
    public Command intakeCommand(double voltage){
        return run(()-> runIntake(voltage));
    }

    public Command stopIntake(){
        return runOnce(()-> runIntake(0));
    }

    }
