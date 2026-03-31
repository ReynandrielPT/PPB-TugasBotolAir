package com.example.botolair


import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.animateIntAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun BotolAir(
    modifier: Modifier = Modifier,
    totalAir: Int,
    unit: String,
    airTerminum: Int,
    warnaAir: Color = Color(0xff279EFF),
    warnaBotol: Color = Color.White,
    warnaTutup: Color = Color(0xFF0065B9)
) {

    val persenAir = animateFloatAsState(
        targetValue = (airTerminum.toFloat() / totalAir.toFloat()),
        label = "animasi wave",
        animationSpec = tween(durationMillis = 1000)
    ).value

    val animasiAirTerminum = animateIntAsState(
        targetValue = airTerminum,
        label = "animasi air terpakai",
        animationSpec = tween(durationMillis = 1000)
    ).value

    Box(
        modifier = modifier
            .width(200.dp)
            .height(600.dp)
    ) {

        Canvas(modifier = Modifier.fillMaxSize()) {
            val lebar = size.width
            val tinggi = size.height

            val lebarTutup = size.width * 0.55f
            val tinggiTutup = size.height * 0.13f

            val pathBadan = Path().apply {
                moveTo(lebar * 0.3f, tinggi * 0.1f)
                lineTo(lebar * 0.3f, tinggi * 0.2f)
                quadraticTo(
                    0f, tinggi * 0.3f,
                    0f, tinggi * 0.4f
                )
                lineTo(0f, tinggi * 0.95f)
                quadraticTo(
                    0f, tinggi,
                    lebar * 0.05f, tinggi
                )

                lineTo(lebar * 0.95f, tinggi)
                quadraticTo(
                    lebar, tinggi,
                    lebar, tinggi * 0.95f
                )
                lineTo(lebar, tinggi * 0.4f)
                quadraticTo(
                    lebar, tinggi * 0.3f,
                    lebar * 0.7f, tinggi * 0.2f
                )
                lineTo(lebar * 0.7f, tinggi * 0.2f)
                lineTo(lebar * 0.7f, tinggi * 0.1f)

                close()
            }
            clipPath(
                path = pathBadan
            ) {
                drawRect(
                    color = warnaBotol,
                    size = size,
                    topLeft = Offset(0f, 0f)
                )

                val posisiYAir = (1 - persenAir) * size.height

                val pathAir = Path().apply {
                    moveTo(
                        x = 0f,
                        y = posisiYAir
                    )
                    lineTo(
                        x = size.width,
                        y = posisiYAir
                    )
                    lineTo(
                        x = size.width,
                        y = size.height
                    )
                    lineTo(
                        x = 0f,
                        y = size.height
                    )
                    close()
                }
                drawPath(
                    path = pathAir,
                    color = warnaAir,
                )
            }

            //Draw the bottle cap
            drawRoundRect(
                color = warnaTutup,
                size = Size(lebarTutup, tinggiTutup),
                topLeft = Offset(size.width / 2 - lebarTutup / 2f, 0f),
                cornerRadius = CornerRadius(45f, 45f)
            )


        }
        val text = buildAnnotatedString {
            withStyle(
                style = SpanStyle(
                    color = if (persenAir > 0.5f) warnaBotol else warnaAir,
                    fontSize = 44.sp
                )
            ) {
                append(animasiAirTerminum.toString())
            }
            withStyle(
                style = SpanStyle(
                    color = if (persenAir > 0.5f) warnaBotol else warnaAir,
                    fontSize = 22.sp
                )
            ) {
                append(" ")
                append(unit)
            }
        }

        Box(
            modifier = Modifier
                .fillMaxSize()
                .fillMaxHeight(),
            contentAlignment = Alignment.Center
        ) {
            Text(text = text)
        }
    }
}


@Preview
@Composable
fun BotolAirPreview() {
    BotolAir(
        totalAir = 2500,
        unit = "ml",
        airTerminum = 120
    )
}