package org.firstinspires.ftc.teamcode.Teleoperado;

import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.IMU;

import org.firstinspires.ftc.robotcore.external.navigation.YawPitchRollAngles;
import org.firstinspires.ftc.teamcode.Sistemas.Canhao.Canhao1Controle;
import org.firstinspires.ftc.teamcode.Sistemas.Movimentacao.Andar1Controle;
import org.firstinspires.ftc.teamcode.Sistemas.Elevador.Eleva1Controle;
import org.firstinspires.ftc.teamcode.Sistemas.Rampa.Rampa1Controle;

// Classe responsável pelo controle teleoperado do robô usando um controle.
// Esta classe permite ao operador controlar todos os sistemas do robô em tempo real
// através do gamepad, incluindo movimentação, canhão, elevador e rampa.
@TeleOp(name="Controlar 1 controle")
public class Teleop1Controle extends OpMode {

    // Instâncias dos sistemas de controle do robô
    private Andar1Controle andar;     // controle do sistema de movimentação
    private Canhao1Controle Canhao;   // controle do canhão
    private Eleva1Controle Eleva;     // controle do elevador
    private Rampa1Controle Rampa;     // controle da rampa (servo)

    // Parâmetros e referência da IMU (Unidade de Medição Inercial) para orientação
    IMU.Parameters IMUparameters;     // parâmetros da IMU
    IMU imu;                           // referência da IMU
    YawPitchRollAngles robotOrientation; // leitura dos ângulos da IMU

    @Override
    public void init() {
        // cria instâncias dos sistemas usando o hardware configurado
        andar = new Andar1Controle(hardwareMap);
        Canhao = new Canhao1Controle(hardwareMap);
        Eleva = new Eleva1Controle(hardwareMap);
        Rampa = new Rampa1Controle(hardwareMap);

        // obtém a IMU a partir do hardware
        imu = hardwareMap.get(IMU.class, "imu");

        // define como o hub está montado no robô
        IMUparameters = new IMU.Parameters(
                new RevHubOrientationOnRobot(
                        RevHubOrientationOnRobot.LogoFacingDirection.RIGHT,
                        RevHubOrientationOnRobot.UsbFacingDirection.FORWARD
                )
        );

        // inicializa a IMU com a orientação definida acima
        imu.initialize(IMUparameters);
    }

    @Override
    public void loop() {
        // atualiza valores de orientação do robô
        robotOrientation = imu.getRobotYawPitchRollAngles();

        // exibe no telemetry informações do canhão e do servo
        telemetry.addData("Rpm Canhão: ", Canhao.Rpm());
        telemetry.addData("Potência Motor Canhão: ", Canhao.Potencia());
        telemetry.addData("Servo:", Rampa.Controlar(gamepad1));

        telemetry.addLine();

        // exibe valores da IMU
        telemetry.addData("IMU Yaw: ", robotOrientation.getYaw());
        telemetry.addData("IMU Pitch: ", robotOrientation.getPitch());
        telemetry.addData("IMU Roll: ", robotOrientation.getRoll());

        // controla cada subsistema usando o gamepad
        Canhao.Controlar(gamepad1);
        andar.control(gamepad1);
        Eleva.Controlar(gamepad1);
        Rampa.Controlar(gamepad1);
    }
}
