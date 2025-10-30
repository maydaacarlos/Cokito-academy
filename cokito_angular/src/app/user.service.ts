import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http'; // Asegúrate de que se importe de aquí
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class UserService {

  private apiUrl: string = 'http://localhost:8080/api/user'; // URL del backend

  constructor(private http: HttpClient) { }

  getUsers(): Observable<any> {
    return this.http.get(this.apiUrl);
  }
}
