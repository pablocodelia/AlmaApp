package com.example.almaapp.ui.about

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.HelpOutline
import androidx.compose.material.icons.filled.CorporateFare
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Radio
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.almaapp.theme.CopperTerracotta
import com.example.almaapp.theme.DesertDarkBg
import com.example.almaapp.theme.DesertSurfaceCard
import com.example.almaapp.theme.DesertSurfaceVariant
import com.example.almaapp.theme.SolarGold
import com.example.almaapp.theme.TextMuted
import com.example.almaapp.theme.TextPrimary
import com.example.almaapp.theme.TextSecondary

@Composable
fun AboutScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DesertDarkBg)
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = Icons.Default.CorporateFare,
                contentDescription = "ALMA",
                tint = CopperTerracotta,
                modifier = Modifier.size(24.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "ACERCA DEL OBSERVATORIO ALMA",
                color = TextPrimary,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.sp
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Hero Spec Card
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(18.dp))
                .border(1.dp, DesertSurfaceVariant, RoundedCornerShape(18.dp)),
            colors = CardDefaults.cardColors(containerColor = DesertSurfaceCard)
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Text(
                    text = "El Ojo de la Tierra hacia el Universo Fractor",
                    color = SolarGold,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "El Atacama Large Millimeter/submillimeter Array (ALMA) es la asociación astronómica internacional más grande del planeta, operada por ESO, NAOJ y NRAO en cooperación con la República de Chile.",
                    color = TextSecondary,
                    fontSize = 13.sp,
                    lineHeight = 19.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Key Specs Grid
        Text(
            text = "ESPECIFICACIONES TÉCNICAS",
            color = CopperTerracotta,
            fontWeight = FontWeight.Bold,
            fontSize = 12.sp,
            letterSpacing = 1.sp
        )

        Spacer(modifier = Modifier.height(10.dp))

        Row(modifier = Modifier.fillMaxWidth()) {
            Box(modifier = Modifier.weight(1f)) {
                SpecTile(
                    icon = Icons.Default.Radio,
                    title = "66 Antenas",
                    subtitle = "Parábola de 12m y 7m interconectadas"
                )
            }
            Spacer(modifier = Modifier.width(10.dp))
            Box(modifier = Modifier.weight(1f)) {
                SpecTile(
                    icon = Icons.Default.LocationOn,
                    title = "5.000m Altitud",
                    subtitle = "Llano de Chajnantor, San Pedro de Atacama"
                )
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        Row(modifier = Modifier.fillMaxWidth()) {
            Box(modifier = Modifier.weight(1f)) {
                SpecTile(
                    icon = Icons.Default.Public,
                    title = "Bandas 3 a 10",
                    subtitle = "Ondas milimétricas y submilimétricas"
                )
            }
            Spacer(modifier = Modifier.width(10.dp))
            Box(modifier = Modifier.weight(1f)) {
                SpecTile(
                    icon = Icons.Default.Shield,
                    title = "Seguridad Clic",
                    subtitle = "OSF (2.900m) y AOS (5.000m) regulados"
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // FAQ Section
        Text(
            text = "PREGUNTAS FRECUENTES PARA VISITANTES",
            color = SolarGold,
            fontWeight = FontWeight.Bold,
            fontSize = 12.sp,
            letterSpacing = 1.sp
        )

        Spacer(modifier = Modifier.height(10.dp))

        FaqItem(
            question = "¿Es posible visitar las antenas a 5.000 metros?",
            answer = "Por razones extremas de seguridad médica y falta de oxígeno (hipoxia), el público general visita únicamente el Centro de Apoyo a las Operaciones (OSF) ubicado a 2.900m."
        )

        Spacer(modifier = Modifier.height(10.dp))

        FaqItem(
            question = "¿Con cuánta anticipación debo agendar mi visita?",
            answer = "Debido a la alta demanda educativa internacional, se requiere enviar el formulario de inscripción con al menos 2 a 4 semanas de anticipación."
        )

        Spacer(modifier = Modifier.height(30.dp))
    }
}

@Composable
fun SpecTile(icon: ImageVector, title: String, subtitle: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = DesertSurfaceCard)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Icon(imageVector = icon, contentDescription = title, tint = CopperTerracotta, modifier = Modifier.size(24.dp))
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = title, color = TextPrimary, fontWeight = FontWeight.Bold, fontSize = 13.sp)
            Text(text = subtitle, color = TextMuted, fontSize = 10.sp, lineHeight = 14.sp)
        }
    }
}

@Composable
fun FaqItem(question: String, answer: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = DesertSurfaceCard)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.AutoMirrored.Filled.HelpOutline, contentDescription = "FAQ", tint = SolarGold, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = question, color = TextPrimary, fontWeight = FontWeight.Bold, fontSize = 13.sp)
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(text = answer, color = TextSecondary, fontSize = 12.sp, lineHeight = 17.sp)
        }
    }
}
