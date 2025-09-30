// // import { HttpClient } from '@angular/common/http';
// // import { Injectable } from '@angular/core';
// // import { Observable } from 'rxjs';

// // @Injectable({ providedIn: 'root' })
// // export class TaskService {
// //   private apiUrl = 'http://localhost:8080/api/tasks';

// //   constructor(private http: HttpClient) {}

// //   getTasks(): Observable<any[]> {
// //     return this.http.get<any[]>(this.apiUrl);
// //   }

// //   createTask(task: any): Observable<any> {
// //     return this.http.post<any>(this.apiUrl, task);
// //   }

// //   updateTask(id: number, task: any): Observable<any> {
// //     return this.http.put<any>(`${this.apiUrl}/${id}`, task);
// //   }

// //   deleteTask(id: number): Observable<any> {
// //     return this.http.delete<any>(`${this.apiUrl}/${id}`);
// //   }
// // }





// import { HttpClient, HttpHeaders } from '@angular/common/http';
// import { Injectable } from '@angular/core';
// import { Observable } from 'rxjs';
// import { AuthService } from '../auth/auth.service';

// @Injectable({ providedIn: 'root' })
// export class TaskService {
//   private apiUrl = 'http://localhost:8080/api/tasks';

//   constructor(
//     private http: HttpClient,
//     private authService: AuthService
//   ) {}

//   // FIX: Return the headers object properly
//   private getAuthHeaders() {
//     const token = this.authService.getToken();
//     console.log('🔐 JWT Token being used:', token);
    
//     return {
//       headers: new HttpHeaders({
//         'Content-Type': 'application/json',
//         'Authorization': `Bearer ${token}`
//       })
//     };
//   }

//   getTasks(): Observable<any[]> {
//     console.log('📡 Sending GET request with auth headers');
//     return this.http.get<any[]>(this.apiUrl, this.getAuthHeaders());
//   }

//   createTask(task: any): Observable<any> {
//     console.log('📡 Sending POST request with task:', task);
//     return this.http.post<any>(this.apiUrl, task, this.getAuthHeaders());
//   }

//   updateTask(id: number, task: any): Observable<any> {
//     return this.http.put<any>(`${this.apiUrl}/${id}`, task, this.getAuthHeaders());
//   }

//   deleteTask(id: number): Observable<any> {
//     return this.http.delete<any>(`${this.apiUrl}/${id}`, this.getAuthHeaders());
//   }
// }
















import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';

@Injectable({ providedIn: 'root' })
export class TaskService {
  private apiUrl = 'http://localhost:8080/api/tasks';

  constructor(private http: HttpClient) {}

  getTasks(): Observable<any[]> {
    console.log('📡 Getting tasks from:', this.apiUrl);
    return this.http.get<any[]>(this.apiUrl);
  }

  createTask(task: any): Observable<any> {
    console.log('📡 Creating task:', task);
    return this.http.post<any>(this.apiUrl, task);
  }

  updateTask(id: number, task: any): Observable<any> {
    return this.http.put<any>(`${this.apiUrl}/${id}`, task);
  }

  deleteTask(id: number): Observable<any> {
    return this.http.delete<any>(`${this.apiUrl}/${id}`);
  }
}