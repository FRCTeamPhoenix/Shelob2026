// Copyright (c) 2026 Team 2342
// https://github.com/FRCTeamPhoenix
//
// This source code is licensed under the MIT License.
// See the LICENSE file in the root directory of this project.

package org.team2342.frc;

/**
 * The Constants class provides a convenient place for teams to hold robot-wide numerical or boolean
 * constants. This class should not be used for any other purpose. All constants should be declared
 * globally (i.e. public static). Do not put anything functional in this class.
 *
 * <p>It is advised to statically import this class (or one of its inner classes) wherever the
 * constants are needed, to reduce verbosity.
 */
public final class Constants {
  public static final class DriveConstants{
    public static final double CONTROLLER_DEADBAND = 0.1;

  }

  public static final class CANConstants{
    public static final int FRONT_LEFT_MOTOR = 30;
    public static final int BACK_LEFT_MOTOR = 49;
    public static final int FRONT_RIGHT_MOTOR = 60;
    public static final int BACK_RIGHT_MOTOR = 55;

    public static final int SHOOTER_LEFT_MOTOR = 62;
    public static final int SHOOTER_RIGHT_MOTOR = 61;
  }
}

