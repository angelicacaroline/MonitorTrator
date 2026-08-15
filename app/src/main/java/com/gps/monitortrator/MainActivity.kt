package com.gps.monitortrator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.gps.monitortrator.ui.theme.MonitorTratorTheme

data class MonitorTractor(
    val modelo: String,
    val velocidadeKmh: Int,
    val rotacaoRpm: Int,
    val nivelCombustivel: Double,
    val temperaturaMotor: Int,
    val latitude: Double,
    val longitude: Double,
    val implementoAcoplado: String?
)
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MonitorTratorTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MonitorTratorScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun MonitorTratorScreen(
    modifier: Modifier = Modifier
){
    val trator = MonitorTractor(
        modelo = "John Deere 8400R",
        velocidadeKmh = 12,
        rotacaoRpm = 1850,
        nivelCombustivel = 0.65,
        temperaturaMotor = 92,
        latitude = -20.382715,
        longitude = -51.032394,
        implementoAcoplado = "DB74")

    Column(
        modifier = modifier.fillMaxSize().padding(24.dp)
    ){
        Text(text = "=======================================")
        Text(
            text = "Monitor Agricola",
            //style = MaterialTheme.typography.headlineMedium,
            style = MaterialTheme.typography.headlineLarge.copy(
                fontWeight = FontWeight.Bold,
                //letterSpacing = 1.5.sp,
                color = MaterialTheme.colorScheme.primary
            ),
            fontFamily = FontFamily.Monospace,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center
        )
        Spacer(modifier= Modifier.height(24.dp))
        Text(text = "=======================================")


        Text(
            text = "Máquina: ${trator.modelo}",
            style= MaterialTheme.typography.titleMedium
        )
        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Velocidade: ${trator.velocidadeKmh} km/h"
        )
        Text(
            text = "Rotação: ${trator.rotacaoRpm} RPM"
        )
        Spacer(modifier = Modifier.height(16.dp))

        val porcentagemCombustivel = (trator.nivelCombustivel*100).toInt()

        Text(
            text = "Combustivel: $porcentagemCombustivel%"
        )

        LinearProgressIndicator(
            progress = { trator.nivelCombustivel.toFloat() },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        val statusTemperatura = when{
            trator.temperaturaMotor > 100 ->
                "SUPERAQUECIMENTO! PARAR AGORA"

            trator.temperaturaMotor > 85 ->
                "TEMPERATURA NORMAL"
            else ->
                "MOTOR FRIO. AQUECENDO"
        }
        Text(
            text = "Temperatura: ${trator.temperaturaMotor}°C"
        )
        Text(
            text = statusTemperatura
        )
        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Implemento: ${trator.implementoAcoplado ?: "NENHUM IMPLEMENTO DETECTADO"}"
        )
        Spacer(modifier= Modifier.height(16.dp))

        Text(
            text = "GPS"
        )
        Text(
            text = "Latitude: %.4f".format(trator.latitude)
        )
        Text(
            text = "Longitude: %.4f".format(trator.longitude)
        )
    }
}