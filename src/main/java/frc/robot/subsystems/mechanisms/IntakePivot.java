// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.mechanisms;

import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkClosedLoopController;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkBase.ControlType;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.SparkMaxConfig;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;

public class IntakePivot extends SubsystemBase {
  /** Creates a new IntakePivot. */
  private SparkMax m_intakePivotMotor;
  public double intakeDownValue = 2.57;
  private final SparkClosedLoopController m_intakePivotPID;

  public IntakePivot() {
    m_intakePivotMotor = new SparkMax(Constants.SwerveConstants.kIntakePivotMotorPort, MotorType.kBrushless);
    
    SparkMaxConfig config = new SparkMaxConfig();
    config.smartCurrentLimit(30).idleMode(IdleMode.kBrake);
    config.closedLoop.p(5).feedForward.kS(0.5);
    m_intakePivotMotor.configure(config, ResetMode.kResetSafeParameters, PersistMode.kNoPersistParameters);
    m_intakePivotPID = m_intakePivotMotor.getClosedLoopController();
  }
  
  public void intakeSetPosition(double position) {
    m_intakePivotPID.setSetpoint(position, ControlType.kPosition);
  }

  public void intakeStopPosition() {
    m_intakePivotMotor.stopMotor();
  }

  public void intakeSetSpeed() {
    m_intakePivotMotor.set(0.1);
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
    SmartDashboard.putNumber("Intake Pivot Anlge", m_intakePivotMotor.getEncoder().getPosition());
    SmartDashboard.putNumber("Intake setpoint 67", m_intakePivotPID.getSetpoint());
    SmartDashboard.putNumber("intake pivot motor", m_intakePivotMotor.getAppliedOutput());
  }
}
