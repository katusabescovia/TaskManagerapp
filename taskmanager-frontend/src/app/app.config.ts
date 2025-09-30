import { ApplicationConfig, importProvidersFrom } from '@angular/core';
import { provideRouter } from '@angular/router';
import { provideHttpClient, withInterceptors } from '@angular/common/http';
import { provideAnimations } from '@angular/platform-browser/animations';
import { MatDialogModule } from '@angular/material/dialog';
import { authInterceptor } from './http-interceptors/auth.interceptors'; 

import { routes } from './app-routing.module';
import { JwtInterceptor } from './shared/jwt.interceptor';

export const appConfig: ApplicationConfig = {
  providers: [
    provideRouter(routes),
    provideHttpClient(withInterceptors([JwtInterceptor, authInterceptor])),
    provideAnimations(),
    importProvidersFrom(MatDialogModule)
  ]
};