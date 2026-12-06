package com.ka.courierka.presentation.register

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import com.ka.courierka.R
import com.ka.courierka.courier.User
import com.ka.courierka.presentation.events.RegistrationUIEvent
import com.ka.courierka.tools.Constants

@Composable
internal fun RegScreen(
    navController: NavHostController,
    viewModel: RegistrationViewModel = hiltViewModel()
) {

    val state by viewModel.state.collectAsStateWithLifecycle()

    var courier by remember { mutableStateOf("") }
    var customer by remember { mutableStateOf("") }
    courier = stringResource(R.string.courier)
    customer = stringResource(R.string.customer)

    Column(
        modifier = Modifier
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = stringResource(id = R.string.courier),
            fontSize = 40.sp,
            color = colorResource(id = R.color.purple_500),
            modifier = Modifier
                .fillMaxWidth(),
            textAlign = TextAlign.Center
        )
        TextField(value = state.email, onValueChange = { email2 ->
            viewModel.handleEvent(RegistrationUIEvent.OnChangeEmail(email2))
        }, placeholder = { Text(stringResource(R.string.emails)) }, modifier = Modifier
            .padding(10.dp)
            .fillMaxWidth()
        )
        TextField(value = state.password, onValueChange = { pas ->
            viewModel.handleEvent(RegistrationUIEvent.OnChangePassword(pas))

        }, placeholder = { Text(stringResource(R.string.password)) }, modifier = Modifier
            .padding(10.dp)
            .fillMaxWidth()
        )
        TextField(
            value = state.name, onValueChange = { changedName ->
                viewModel.handleEvent(RegistrationUIEvent.OnChangeName(changedName))
            }, modifier = Modifier
                .padding(Constants.padding.dp)
                .fillMaxWidth()
        )

        TextField(
            value = state.lastName, onValueChange = { changedLastName ->
                viewModel.handleEvent(RegistrationUIEvent.OnEnterLastName(changedLastName))
            }, modifier = Modifier
                .padding(Constants.padding.dp)
                .fillMaxWidth()
        )
        TextField(
            value = state.age.toString(), onValueChange = { changedAge ->
                viewModel.handleEvent(RegistrationUIEvent.OnEnterAge(changedAge.toInt()))
            },
            modifier = Modifier
                .padding(Constants.padding.dp)
                .fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )
        TextField(
            value = state.city, onValueChange = { changedCity ->
                viewModel.handleEvent(RegistrationUIEvent.OnEnterCity(changedCity))
            },
            modifier = Modifier
                .padding(Constants.padding.dp)
                .fillMaxWidth()
        )
        Box {
            IconButton(onClick = { viewModel.handleEvent(RegistrationUIEvent.OnDropMenu(true))
                 }) {
                Icon(Icons.Default.MoreVert, contentDescription = "Показать меню")
            }

            DropdownMenu(
                expanded = state.expanded,
                onDismissRequest = { viewModel.handleEvent(RegistrationUIEvent.OnDropMenu(false)) }
            ) {
                DropdownMenuItem(
                    onClick = {
                        viewModel.handleEvent(RegistrationUIEvent.OnCourier(false))
                        viewModel.handleEvent(RegistrationUIEvent.OnDropMenu(false))
                        viewModel.handleEvent(RegistrationUIEvent.OnEnterTypeUser(courier))
                    },
                    text = {
                        Text(stringResource(id = R.string.courier))

                    }
                )
                DropdownMenuItem(
                    onClick = {
                        viewModel.handleEvent(RegistrationUIEvent.OnCourier(true))
                        viewModel.handleEvent(RegistrationUIEvent.OnDropMenu(false))
                        viewModel.handleEvent(RegistrationUIEvent.OnEnterTypeUser(customer))
                    },
                    text = {
                        Text(stringResource(id = R.string.customer))

                    }
                )
            }
        }
        Button(
            onClick = {
                viewModel.handleEvent(RegistrationUIEvent.OnRegistration)
                navController.popBackStack()
            },
            shape = RoundedCornerShape(10.dp),
            modifier = Modifier
                .padding(10.dp)
                .fillMaxWidth()
        ) { Text(stringResource(id = R.string.sign_up), fontSize = 28.sp) }


    }
}