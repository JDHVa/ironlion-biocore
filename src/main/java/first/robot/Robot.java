// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package first.robot;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import org.littletonrobotics.junction.LogFileUtil;
import org.littletonrobotics.junction.LoggedRobot;
import org.littletonrobotics.junction.Logger;
import org.littletonrobotics.junction.networktables.NT4Publisher;
import org.littletonrobotics.junction.wpilog.WPILOGReader;
import org.littletonrobotics.junction.wpilog.WPILOGWriter;
import org.wpilib.command2.Command;
import org.wpilib.command2.CommandScheduler;
import org.wpilib.command2.button.CommandGamepad;
import org.wpilib.command2.button.Trigger;
import first.robot.Constants.OperatorConstants;
import first.robot.commands.Autos;
import first.robot.commands.ExampleCommand;
import first.robot.subsystems.ExampleSubsystem;

public class Robot extends LoggedRobot {
  private static final DateTimeFormatter SIM_LOG_NAME =
      DateTimeFormatter.ofPattern("'logs/akit_'yy-MM-dd_HH-mm-ss'.wpilog'");

  private Command autonomousCommand;

  private final ExampleSubsystem exampleSubsystem;
  private final CommandGamepad driverController;

  public Robot() {
    configureLogging();

    exampleSubsystem = new ExampleSubsystem();
    driverController = new CommandGamepad(OperatorConstants.DRIVER_CONTROLLER_PORT);
    configureBindings();
  }

  private void configureLogging() {
    Logger.recordMetadata("ProjectName", "IronLion");

    switch (Constants.currentMode) {
      case REAL -> {
        Logger.addDataReceiver(new WPILOGWriter());
        Logger.addDataReceiver(new NT4Publisher());
        Logger.setVendorLogDirectory("/home/systemcore/logs/");
      }
      case SIM -> {
        // Full file name on purpose: AdvantageKit auto-rename fails on Windows and retries every loop.
        String logName = LocalDateTime.now().format(SIM_LOG_NAME);
        Logger.addDataReceiver(new WPILOGWriter(logName).withNoCompression());
        Logger.addDataReceiver(new NT4Publisher());
      }
      case REPLAY -> {
        setUseTiming(false);
        String logPath = LogFileUtil.findReplayLog();
        Logger.setReplaySource(new WPILOGReader(logPath));
        Logger.addDataReceiver(
            new WPILOGWriter(LogFileUtil.addPathSuffix(logPath, "_sim")).withNoCompression());
      }
    }

    Logger.start();
  }

  private void configureBindings() {
    new Trigger(exampleSubsystem::exampleCondition).onTrue(new ExampleCommand(exampleSubsystem));
    driverController.faceRight().whileTrue(exampleSubsystem.exampleMethodCommand());
  }

  @Override
  public void robotPeriodic() {
    CommandScheduler.getInstance().run();
  }

  @Override
  public void disabledStart() {}

  @Override
  public void disabledPeriodic() {}

  @Override
  public void autonomousStart() {
    autonomousCommand = Autos.exampleAuto(exampleSubsystem);

    if (autonomousCommand != null) {
      CommandScheduler.getInstance().schedule(autonomousCommand);
    }
  }

  @Override
  public void autonomousPeriodic() {}

  @Override
  public void autonomousEnd() {
    if (autonomousCommand != null) {
      autonomousCommand.cancel();
    }
  }

  @Override
  public void teleopStart() {}

  @Override
  public void teleopPeriodic() {}

  @Override
  public void utilityStart() {
    CommandScheduler.getInstance().cancelAll();
  }

  @Override
  public void utilityPeriodic() {}

  @Override
  public void simulationStart() {}

  @Override
  public void simulationPeriodic() {}
}
