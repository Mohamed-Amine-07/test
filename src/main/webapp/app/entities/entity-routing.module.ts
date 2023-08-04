import { NgModule } from '@angular/core';
import { RouterModule } from '@angular/router';

@NgModule({
  imports: [
    RouterModule.forChild([
      {
        path: 'siren',
        data: { pageTitle: 'legalReferentialApiApp.siren.home.title' },
        loadChildren: () => import('./siren/siren.module').then(m => m.SirenModule),
      },
      {
        path: 'siret',
        data: { pageTitle: 'legalReferentialApiApp.siret.home.title' },
        loadChildren: () => import('./siret/siret.module').then(m => m.SiretModule),
      },
      {
        path: 'routing-code',
        data: { pageTitle: 'legalReferentialApiApp.routingCode.home.title' },
        loadChildren: () => import('./routing-code/routing-code.module').then(m => m.RoutingCodeModule),
      },
      {
        path: 'address-line',
        data: { pageTitle: 'legalReferentialApiApp.addressLine.home.title' },
        loadChildren: () => import('./address-line/address-line.module').then(m => m.AddressLineModule),
      },
      /* jhipster-needle-add-entity-route - JHipster will add entity modules routes here */
    ]),
  ],
})
export class EntityRoutingModule {}
