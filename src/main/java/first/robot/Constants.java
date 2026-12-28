// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package first.robot;

import org.wpilib.framework.RobotBase;

public final class Constants {
  public static final Mode simMode = Mode.valueOf(System.getProperty("simMode", "SIM"));
  public static final Mode currentMode = Mode.select(RobotBase.isReal(), simMode);

  public enum Mode {
    REAL,
    SIM,
    REPLAY;

    static Mode select(boolean isReal, Mode desktopMode) {
      return isReal ? REAL : desktopMode;
    }
  }

  public static class OperatorConstants {
    public static final int DRIVER_CONTROLLER_PORT = 0;
  }
}
