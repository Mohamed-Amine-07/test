import { NgModule } from '@angular/core';
import { RouterModule } from '@angular/router';

@NgModule({
  imports: [
    RouterModule.forChild([
      {
        path: 'recipient-siren',
        data: { pageTitle: 'legalReferentialApp.recipientSiren.home.title' },
        loadChildren: () => import('./recipient-siren/recipient-siren.module').then(m => m.RecipientSirenModule),
      },
      {
        path: 'recipient-siret',
        data: { pageTitle: 'legalReferentialApp.recipientSiret.home.title' },
        loadChildren: () => import('./recipient-siret/recipient-siret.module').then(m => m.RecipientSiretModule),
      },
      {
        path: 'recipient-routing-code',
        data: { pageTitle: 'legalReferentialApp.recipientRoutingCode.home.title' },
        loadChildren: () => import('./recipient-routing-code/recipient-routing-code.module').then(m => m.RecipientRoutingCodeModule),
      },
      {
        path: 'reference-details',
        data: { pageTitle: 'legalReferentialApp.referenceDetails.home.title' },
        loadChildren: () => import('./reference-details/reference-details.module').then(m => m.ReferenceDetailsModule),
      },
      /* jhipster-needle-add-entity-route - JHipster will add entity modules routes here */
    ]),
  ],
})
export class EntityRoutingModule {}
