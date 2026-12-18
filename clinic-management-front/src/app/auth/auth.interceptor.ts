import { Injectable } from '@angular/core';
import { HttpEvent, HttpHandler, HttpInterceptor, HttpRequest } from '@angular/common/http';
import { Observable } from 'rxjs';
import { AuthService } from '../services/auth.service';

@Injectable()
export class AuthInterceptor implements HttpInterceptor {
  constructor(private authService: AuthService) {}

  intercept(request: HttpRequest<unknown>, next: HttpHandler): Observable<HttpEvent<unknown>> {
    const userId = this.authService.getUserId();
    if (userId === null) return next.handle(request);

    const updatedRequest = request.clone({
      setHeaders: { 'X-User-Id': String(userId) }
    });
    return next.handle(updatedRequest);
  }
}
