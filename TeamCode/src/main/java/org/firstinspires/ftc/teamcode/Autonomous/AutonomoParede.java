package org.firstinspires.ftc.teamcode.Autonomous;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;

@Autonomous(name="Auto Parede")
public class AutonomoParede extends LinearOpMode {

    DcMotorEx motorLauncher, motorElevator, motorRight, motorLeft;

    @Override
    public void runOpMode() {
        // Mapeamento dos motores
        motorLeft = hardwareMap.get(DcMotorEx.class, "motor0");
        motorRight = hardwareMap.get(DcMotorEx.class, "motor1");
        motorLauncher = hardwareMap.get(DcMotorEx.class, "motor2");
        motorElevator = hardwareMap.get(DcMotorEx.class, "motor3");

        // Reset de encoders dos motores de tração
        motorLeft.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        motorRight.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        // Coloca todos para usar o encoder (menos launcher e elevator que só precisam de power)
        motorLeft.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        motorRight.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        // Inverte motores necessários
        motorRight.setDirection(DcMotor.Direction.REVERSE);
        motorLauncher.setDirection(DcMotor.Direction.REVERSE);

        waitForStart();

        if (isStopRequested()) return;

        // ROTINA AUTÔNOMA
        moveTicks(400, 0, 1); // Rotaciona o robô para alinhar com a cesta
        launcherOn(.85); // Usa a potência certa levando a distância em consideração
        sleep(2500); // Espera o lançador atingir a velocidade ideal
        elevatorUp(-.9 ); // Liga o elevador para lançar o primeiro artefato
        sleep(2000); // Espera o lançador recuperar a velocidade
        elevatorStop(); // Para o elevador
        launcherOn(.8); // Mantém o lançador girando mais devagar
        sleep(2000); // Espera o lançador chegar a velocidade ideal
        // Lançamento do artefato usando inércia
        moveTicks(470, 500, 1);
        moveTicks(-350, -350, 1);
        moveTicks(500, 500, 1);
        launcherOff(); // Desliga o lançador
    }

    // FUNÇÕES

    // Controle dos motores
    public void drive(double leftPower, double rightPower) {
        motorLeft.setPower(leftPower);
        motorRight.setPower(rightPower);
    }

    // Movimento com ticks usando encoder
    public void moveTicks(int leftTicks, int rightTicks, double power) {
        int targetLeft = motorLeft.getCurrentPosition() + leftTicks;
        int targetRight = motorRight.getCurrentPosition() + rightTicks;

        motorLeft.setTargetPosition(targetLeft);
        motorRight.setTargetPosition(targetRight);

        motorLeft.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        motorRight.setMode(DcMotor.RunMode.RUN_TO_POSITION);

        motorLeft.setPower(power);
        motorRight.setPower(power);

        // Espera até chegar no alvo
        while (opModeIsActive() && (motorLeft.isBusy() || motorRight.isBusy())) {
            idle();
        }

        stopDrive();

        // Volta para RUN_USING_ENCODER
        motorLeft.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        motorRight.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    }

    // Para a tração
    public void stopDrive() {
        motorLeft.setPower(0);
        motorRight.setPower(0);
    }

    // Lançador
    public void launcherOn(double power) { motorLauncher.setPower(power); }
    public void launcherOff() { motorLauncher.setPower(0); }

    // Retorna RPM real do lançador (motor 28 ticks/rev)
    public double Rpm() {
        return (motorLauncher.getVelocity() / 28.0) * 60.0;
    }

    // Elevador
    public void elevatorUp(double power) { motorElevator.setPower(power); }
    public void elevatorStop() { motorElevator.setPower(0); }
}