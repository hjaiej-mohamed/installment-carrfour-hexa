import { Component, OnInit } from '@angular/core';
import { OrderServiceService } from '../core/services/order-service.service';
import { OrderRequets } from '../core/models/OrderRequets';
import { PaymentMethod } from '../core/models/PaymentMethod';
import { FormControl, FormGroup } from '@angular/forms';
import { PaymentSchedule } from '../core/models/PaymentSchedule';

@Component({
  selector: 'app-orders',
  standalone: false,
  templateUrl: './orders.component.html',
  styleUrl: './orders.component.css'
})
export class OrdersComponent implements OnInit{
  paymentSchedule!: PaymentSchedule;
  loading:boolean=false
  totalOrderAmount=1200
  paymentMethod = PaymentMethod
  constructor(private orderService:OrderServiceService){}
  ngOnInit(): void {
   
  }
  addOrder(paymentMethod:PaymentMethod){
    this.loading=true
    // const order:OrderRequets ={
    //   "paymentMethod":"THREE_INSTALLMENTS",
    //   "totalAmount":200
    // }
    const form= new FormGroup({
      "paymentMethod": new FormControl(paymentMethod),
      "totalAmount":new FormControl(this.totalOrderAmount)
    })
    this.orderService.placeOrder(form.value as OrderRequets).subscribe((response)=>{
      console.log("order palced:"+response)
      this.paymentSchedule=response.paymentSchedule
        this.loading=false
    },error=>{
      console.log("Error:"+error)
      this.loading=false
      alert("Un error occured")
    })
  }

}
