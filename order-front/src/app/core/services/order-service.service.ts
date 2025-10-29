import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { OrderRequets } from '../models/OrderRequets';
import { OrderResponse } from '../models/OrderResponse';

@Injectable({
  providedIn: 'root'
})
export class OrderServiceService {
  private url ="http://localhost:8080/api/v1/orders/"

  constructor(private http: HttpClient) { }

  placeOrder(order:OrderRequets):Observable<OrderResponse>{
    return this.http.post<OrderResponse>(this.url,order);
  }
  
}
