package com.example.almaapp.ui.visits

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ListAlt
import androidx.compose.material.icons.filled.Badge
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.School
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.almaapp.domain.model.VisitReservation
import com.example.almaapp.theme.AccentError
import com.example.almaapp.theme.AccentSuccess
import com.example.almaapp.theme.CopperTerracotta
import com.example.almaapp.theme.DesertDarkBg
import com.example.almaapp.theme.DesertSurfaceCard
import com.example.almaapp.theme.DesertSurfaceVariant
import com.example.almaapp.theme.SolarGold
import com.example.almaapp.theme.TextMuted
import com.example.almaapp.theme.TextPrimary
import com.example.almaapp.theme.TextSecondary

@Composable
fun VisitsScreen(viewModel: VisitsViewModel) {
    var selectedTab by remember { mutableIntStateOf(0) }
    val formState by viewModel.formState.collectAsState(initial = VisitFormState())
    val reservationsList by viewModel.reservations.collectAsState(initial = emptyList())

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DesertDarkBg)
    ) {
        TabRow(
            selectedTabIndex = selectedTab,
            containerColor = DesertSurfaceCard,
            contentColor = CopperTerracotta,
            indicator = { tabPositions ->
                TabRowDefaults.SecondaryIndicator(
                    modifier = Modifier.tabIndicatorOffset(tabPositions[selectedTab]),
                    color = CopperTerracotta
                )
            }
        ) {
            Tab(
                selected = selectedTab == 0,
                onClick = { selectedTab = 0 },
                text = {
                    Text(
                        text = "Nueva Reserva",
                        fontWeight = if (selectedTab == 0) FontWeight.Bold else FontWeight.Normal,
                        color = if (selectedTab == 0) CopperTerracotta else TextMuted
                    )
                }
            )
            Tab(
                selected = selectedTab == 1,
                onClick = { selectedTab = 1 },
                text = {
                    Text(
                        text = "Mis Reservas (${reservationsList.size})",
                        fontWeight = if (selectedTab == 1) FontWeight.Bold else FontWeight.Normal,
                        color = if (selectedTab == 1) CopperTerracotta else TextMuted
                    )
                }
            )
        }

        when (selectedTab) {
            0 -> VisitFormTab(formState = formState, viewModel = viewModel)
            1 -> VisitReservationsListTab(reservations = reservationsList, onCancel = { viewModel.cancelReservation(it) })
        }
    }
}

@Composable
fun VisitFormTab(
    formState: VisitFormState,
    viewModel: VisitsViewModel
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text(
            text = "REGISTRO DE VISITA O CHARLA ALMA",
            color = SolarGold,
            fontWeight = FontWeight.Bold,
            fontSize = 15.sp,
            letterSpacing = 1.sp
        )
        Text(
            text = "Complete el formulario para solicitar su cupo presencial en las instalaciones del observatorio.",
            color = TextSecondary,
            fontSize = 12.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Success / Error alerts
        formState.successMessage?.let { msg ->
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(10.dp))
                    .background(AccentSuccess.copy(alpha = 0.2f))
                    .border(1.dp, AccentSuccess, RoundedCornerShape(10.dp))
                    .padding(12.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.CheckCircle, contentDescription = "Éxito", tint = AccentSuccess)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = msg, color = TextPrimary, fontSize = 13.sp, fontWeight = FontWeight.Medium)
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
        }

        formState.errorMessage?.let { msg ->
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(10.dp))
                    .background(AccentError.copy(alpha = 0.2f))
                    .border(1.dp, AccentError, RoundedCornerShape(10.dp))
                    .padding(12.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Cancel, contentDescription = "Error", tint = AccentError)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = msg, color = AccentError, fontSize = 13.sp, fontWeight = FontWeight.Medium)
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
        }

        // Form Fields
        CustomAlmaTextField(
            value = formState.fullName,
            onValueChange = { viewModel.onFullNameChanged(it) },
            label = "Nombre Completo *",
            icon = Icons.Default.Person
        )

        Spacer(modifier = Modifier.height(12.dp))

        CustomAlmaTextField(
            value = formState.idNumber,
            onValueChange = { viewModel.onIdNumberChanged(it) },
            label = "RUN / Pasaporte *",
            icon = Icons.Default.Badge
        )

        Spacer(modifier = Modifier.height(12.dp))

        CustomAlmaTextField(
            value = formState.email,
            onValueChange = { viewModel.onEmailChanged(it) },
            label = "Correo Electrónico *",
            icon = Icons.Default.Email,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
        )

        Spacer(modifier = Modifier.height(12.dp))

        CustomAlmaTextField(
            value = formState.institution,
            onValueChange = { viewModel.onInstitutionChanged(it) },
            label = "Institución / Colegio / Universidad",
            icon = Icons.Default.School
        )

        Spacer(modifier = Modifier.height(12.dp))

        Row(modifier = Modifier.fillMaxWidth()) {
            Box(modifier = Modifier.weight(1f)) {
                CustomAlmaTextField(
                    value = formState.visitDate,
                    onValueChange = { viewModel.onVisitDateChanged(it) },
                    label = "Fecha Visita (AAAA-MM-DD)",
                    icon = Icons.Default.CalendarMonth
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            Box(modifier = Modifier.weight(1f)) {
                CustomAlmaTextField(
                    value = formState.visitorCount.toString(),
                    onValueChange = { viewModel.onVisitorCountChanged(it.toIntOrNull() ?: 1) },
                    label = "N° Personas (1-40)",
                    icon = Icons.Default.Group,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        CustomAlmaTextField(
            value = formState.notes,
            onValueChange = { viewModel.onNotesChanged(it) },
            label = "Notas Adicionales / Requerimientos de Accesibilidad",
            icon = Icons.AutoMirrored.Filled.ListAlt,
            singleLine = false
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = { viewModel.submitForm() },
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            colors = ButtonDefaults.buttonColors(containerColor = CopperTerracotta),
            shape = RoundedCornerShape(14.dp),
            enabled = !formState.isLoading
        ) {
            if (formState.isLoading) {
                CircularProgressIndicator(color = DesertDarkBg, modifier = Modifier.size(24.dp))
            } else {
                Text(
                    text = "CONFIRMAR Y REGISTRAR EN ROOM DB",
                    color = DesertDarkBg,
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp,
                    letterSpacing = 0.5.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(30.dp))
    }
}

@Composable
fun CustomAlmaTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    singleLine: Boolean = true,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(text = label, color = TextMuted, fontSize = 12.sp) },
        leadingIcon = { Icon(imageVector = icon, contentDescription = null, tint = CopperTerracotta) },
        singleLine = singleLine,
        keyboardOptions = keyboardOptions,
        modifier = Modifier.fillMaxWidth(),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = CopperTerracotta,
            unfocusedBorderColor = DesertSurfaceVariant,
            focusedContainerColor = DesertSurfaceCard,
            unfocusedContainerColor = DesertSurfaceCard,
            focusedTextColor = TextPrimary,
            unfocusedTextColor = TextPrimary
        ),
        shape = RoundedCornerShape(12.dp)
    )
}

@Composable
fun VisitReservationsListTab(
    reservations: List<VisitReservation>,
    onCancel: (Long) -> Unit
) {
    if (reservations.isEmpty()) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(
                    imageVector = Icons.Default.CalendarMonth,
                    contentDescription = "Sin reservas",
                    tint = TextMuted,
                    modifier = Modifier.size(56.dp)
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "No tienes reservas registradas en la base de datos Room.",
                    color = TextSecondary,
                    fontSize = 14.sp
                )
            }
        }
    } else {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(reservations) { item ->
                ReservationItemCard(reservation = item, onCancel = { onCancel(item.id) })
            }
        }
    }
}

@Composable
fun ReservationItemCard(reservation: VisitReservation, onCancel: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .border(1.dp, DesertSurfaceVariant, RoundedCornerShape(14.dp)),
        colors = CardDefaults.cardColors(containerColor = DesertSurfaceCard)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(6.dp))
                        .background(AccentSuccess.copy(alpha = 0.2f))
                        .padding(horizontal = 8.dp, vertical = 2.dp)
                ) {
                    Text(
                        text = "RESERVA #${reservation.id} • ${reservation.status.uppercase()}",
                        color = AccentSuccess,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                IconButton(onClick = onCancel, modifier = Modifier.size(24.dp)) {
                    Icon(
                        imageVector = Icons.Default.Cancel,
                        contentDescription = "Cancelar reserva",
                        tint = AccentError
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = reservation.fullName,
                color = TextPrimary,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "RUN: ${reservation.idNumber} | ${reservation.email}",
                color = TextSecondary,
                fontSize = 12.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Fecha: ${reservation.visitDate}",
                    color = CopperTerracotta,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = "${reservation.visitorCount} Asistentes",
                    color = SolarGold,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }

            if (reservation.institution.isNotBlank()) {
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Institución: ${reservation.institution}",
                    color = TextMuted,
                    fontSize = 11.sp
                )
            }
        }
    }
}
