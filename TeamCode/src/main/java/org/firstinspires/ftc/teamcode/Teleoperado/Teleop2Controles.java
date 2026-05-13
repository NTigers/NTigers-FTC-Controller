package org.firstinspires.ftc.teamcode.Teleoperado;

import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.IMU;

import org.firstinspires.ftc.robotcore.external.navigation.YawPitchRollAngles;
import org.firstinspires.ftc.teamcode.Sistemas.Canhao.Canhao2Controles;
import org.firstinspires.ftc.teamcode.Sistemas.Elevador.Eleva2Controles;
import org.firstinspires.ftc.teamcode.Sistemas.Movimentacao.Andar2Controles;

// Classe responsável pelo controle teleoperado do robô usando dois controles.
// Esta classe permite ao operador controlar todos os sistemas do robô em tempo real
// através de dois gamepads: gamepad1 para movimentação, gamepad2 para canhão e elevador.
@TeleOp(name = "Controlar 2 Controles")
public class Teleop2Controles extends OpMode {

    private Andar2Controles andar;     // controle do sistema de movimentação
    private Canhao2Controles Canhao;   // controle do canhão
    private Eleva2Controles Eleva;     // controle do elevador

    IMU.Parameters IMUparameters;      // parâmetros de orientação da IMU
    IMU imu;                           // instância da IMU
    YawPitchRollAngles robotOrientation; // valores lidos da IMU (Yaw/Pitch/Roll)

    @Override
    public void init() {
        // cria as instâncias dos subsistemas com o hardware configurado
        andar = new Andar2Controles(hardwareMap);
        Canhao = new Canhao2Controles(hardwareMap);
        Eleva = new Eleva2Controles(hardwareMap);

        // obtém a IMU
        imu = hardwareMap.get(IMU.class, "imu");

        // configura a orientação física do hub no robô
        IMUparameters = new IMU.Parameters(
                new RevHubOrientationOnRobot(
                        RevHubOrientationOnRobot.LogoFacingDirection.RIGHT,
                        RevHubOrientationOnRobot.UsbFacingDirection.FORWARD
                )
        );

        // inicializa a IMU com os parâmetros definidos
        imu.initialize(IMUparameters);
    }

    @Override
    public void loop() {
        // lê os valores da IMU a cada ciclo
        robotOrientation = imu.getRobotYawPitchRollAngles();

        // envia informações para o Driver Station
        telemetry.addData("Rpm Canhão: ", Canhao.Rpm());
        telemetry.addData("Potência Motor Canhão: ", Canhao.Potencia());
        telemetry.addLine();
        telemetry.addData("IMU Yaw: ", robotOrientation.getYaw());
        telemetry.addData("IMU Pitch: ", robotOrientation.getPitch());
        telemetry.addData("IMU Roll: ", robotOrientation.getRoll());

        // controla cada subsistema usando o gamepad
        Canhao.Controlar(gamepad2);
        andar.control(gamepad1);
        Eleva.Controlar(gamepad2);
    }
}
