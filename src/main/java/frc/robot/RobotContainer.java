// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import frc.robot.subsystems.swerve.Swerve;
import frc.robot.commands.Teleop;
import frc.robot.controllers.Controllers;



import edu.wpi.first.wpilibj2.command.CommandScheduler;

/**
 * This class is where the bulk of the robot should be declared. Since Command-based is a
 * "declarative" paradigm, very little robot logic should actually be handled in the {@link Robot}
 * periodic methods (other than the scheduler calls). Instead, the structure of the robot (including
 * subsystems, commands, and trigger mappings) should be declared here.
 */
public class RobotContainer {
  private final Swerve swerve;
   
  public RobotContainer() {
    swerve = new Swerve();
    swerve.setDefaultCommand(new Teleop(swerve));

    configureBindings();
  }

  public void configureBindings() {
   if (!Controllers.didControllersChange())
      return;

    // Clear buttons
    CommandScheduler.getInstance().getActiveButtonLoop().clear();
    // CommandScheduler.getInstance().getDefaultButtonLoop().clear();

    Controllers.updateActiveControllerInstance();

  }
  
}
