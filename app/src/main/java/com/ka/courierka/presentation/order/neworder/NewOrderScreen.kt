package com.ka.courierka.presentation.order.neworder


import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import com.ka.courierka.R
import com.ka.courierka.courier.TypeViewModel
import com.ka.courierka.di.TypeOrder
import com.ka.courierka.di.repo.Resource
import com.ka.courierka.presentation.events.NewOrderUIEvent
import com.ka.courierka.tools.Constants.Companion.bigFontSize
import com.ka.courierka.tools.Constants.Companion.buttonFontSize
import com.ka.courierka.tools.Constants.Companion.padding
import com.ka.courierka.tools.Constants.Companion.round

@Composable
internal fun NewOrderScreen(
    navController: NavHostController,
    currentId: String?,
    viewModel: NewOrderViewModel = hiltViewModel(),
    viewModelType: TypeViewModel
) {
    val state by viewModel.state.collectAsStateWithLifecycle()



    val net = remember { mutableStateOf(MutableLiveData<Resource<List<TypeOrder>>>()) }
    net.value = viewModelType.modelItem
    var types = net.value.value?.data

    LaunchedEffect(Unit){
        currentId?.let { viewModel.handleEvent(NewOrderUIEvent.OnEnterCustomer_id(it)) }
    }



    Column(
        modifier = Modifier
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = stringResource(id = R.string.order),
            fontSize = bigFontSize.sp,
            color = colorResource(id = R.color.purple_500),
            modifier = Modifier
                .fillMaxWidth(),
            textAlign = TextAlign.Center
        )

        TextField(
            value = state.name, onValueChange = { name ->
                viewModel.handleEvent(NewOrderUIEvent.OnEnterName(name))
            }, placeholder = { Text("Name") }, modifier = Modifier
                .padding(padding.dp)
                .fillMaxWidth()
        )
        TextField(
            value = state.address, onValueChange = { adress ->
                viewModel.handleEvent(NewOrderUIEvent.OnEnterAddress(adress))
            }, placeholder = { Text("Adress") }, modifier = Modifier
                .padding(padding.dp)
                .fillMaxWidth()
        )
        TextField(
            value = state.recadress, onValueChange = { recadress ->
                viewModel.handleEvent(NewOrderUIEvent.OnEnterRecadress(recadress))
            }, placeholder = { Text("Client's Adress ") },
            modifier = Modifier
                .padding(padding.dp)
                .fillMaxWidth()
        )
        TextField(
            value = state.phone, onValueChange = { phone ->
                viewModel.handleEvent(NewOrderUIEvent.OnEnterPhone(phone))
            }, placeholder = { Text("Phone") },
            modifier = Modifier
                .padding(padding.dp)
                .fillMaxWidth()
        )
        TextField(
            value = state.time, onValueChange = { time ->
                viewModel.handleEvent(NewOrderUIEvent.OnEnterTime(time))
            }, placeholder = { Text("Time") },
            modifier = Modifier
                .padding(padding.dp)
                .fillMaxWidth()
        )
        TextField(
            value = state.isPay, onValueChange = { isPay ->
                viewModel.handleEvent(NewOrderUIEvent.OnEnterIsPay(isPay))
            }, placeholder = { Text("Pay") },
            modifier = Modifier
                .padding(padding.dp)
                .fillMaxWidth()
        )
        TextField(
            value = state.city, onValueChange = { city ->
                viewModel.handleEvent(NewOrderUIEvent.OnEnterCity(city))
            }, placeholder = { Text("City") },
            modifier = Modifier
                .padding(padding.dp)
                .fillMaxWidth()
        )
        TextField(
            value = state.typeOrder, onValueChange = { typeOrder ->
                viewModel.handleEvent(NewOrderUIEvent.OnEnterTypeOrder(typeOrder))
            }, placeholder = { Text("Type Order") },
            modifier = Modifier
                .padding(padding.dp)
                .fillMaxWidth()
        )
        Button(
            onClick = {
                    viewModel.handleEvent(NewOrderUIEvent.CreateNewOrder)
                    navController.navigateUp()



            },
            shape = RoundedCornerShape(round.dp),
            modifier = Modifier
                .padding(padding.dp)
                .fillMaxWidth()
        ) { Text(stringResource(id = R.string.get_order), fontSize = buttonFontSize.sp) }
    }
}
