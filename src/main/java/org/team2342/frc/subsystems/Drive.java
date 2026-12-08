// Copyright (c) 2025 Team 2342
// https://github.com/FRCTeamPhoenix
//
// This source code is licensed under the MIT License.
// See the LICENSE file in the root directory of this project.

package org.team2342.frc.subsystems;

import java.util.function.DoubleSupplier;

import org.team2342.lib.motors.dumb.DumbMotorIO;

import edu.wpi.first.hal.HAL;
import edu.wpi.first.math.MathUtil;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Drive extends SubsystemBase {
    private final DumbMotorIO frontLeft;
    private final DumbMotorIO backLeft;
    private final DumbMotorIO frontRight;
    private final DumbMotorIO backRight;

    public Drive(DumbMotorIO frontLeft, DumbMotorIO backLeft, DumbMotorIO frontRight, DumbMotorIO backRight){
        this.frontLeft = frontLeft;
        this.backLeft = backLeft;
        this.frontRight = frontRight;
        this.backRight = backRight;

        
    }
    public void drive(double left, double right){
        double leftVolts = MathUtil.clamp(left * 12, -12, 12);
        frontLeft.runVoltage(leftVolts);
        backLeft.runVoltage(leftVolts);
        double rightVolts = MathUtil.clamp(right * 12, -12, 12);
        frontRight.runVoltage(rightVolts);
        backRight.runVoltage(rightVolts);
    }

    public Command driveCommand(double left, double right){
        return run(() -> drive(left, right));
    }
    

    public void arcadeDrive(DoubleSupplier xSpeed, DoubleSupplier zRotation, boolean squareInputs) {
        double xSpeedDouble = MathUtil.applyDeadband(xSpeed.getAsDouble(), 0.1);
       double  zRotationDouble = MathUtil.applyDeadband(zRotation.getAsDouble(), 0.1);

        var speeds = arcadeDriveIK(xSpeedDouble, zRotationDouble, squareInputs);

        double leftOutput = speeds.left * 12;
        double rightOutput = speeds.right * 12;

        frontLeft.runVoltage(leftOutput);
        backLeft.runVoltage(leftOutput);
        frontRight.runVoltage(rightOutput);
        backRight.runVoltage(rightOutput);
    }

    public Command arcadeDriveCommand(DoubleSupplier xSpeed, DoubleSupplier zRotation){
        return run(() -> arcadeDrive(xSpeed, zRotation, true));
    }

    public static WheelPower arcadeDriveIK(double xSpeed, double zRotation, boolean squareInputs){
        if (squareInputs) {
            xSpeed = Math.copySign(xSpeed * xSpeed, xSpeed);
            zRotation = Math.copySign(zRotation * zRotation, zRotation);
        }
        double leftSpeed = xSpeed - zRotation;
        double rightSpeed = xSpeed + zRotation;


        double greaterInput = Math.max(Math.abs(xSpeed), Math.abs(zRotation));
        double lesserInput = Math.min(Math.abs(xSpeed), Math.abs(zRotation));
        if (greaterInput == 0.0) {
            return new WheelPower(0.0, 0.0);
        }

        double saturatedInput = (greaterInput + lesserInput) / greaterInput;
        leftSpeed /= saturatedInput;
        rightSpeed /= saturatedInput;
        return new WheelPower(leftSpeed, rightSpeed);
    }

    public record WheelPower(double left, double right) {}


}