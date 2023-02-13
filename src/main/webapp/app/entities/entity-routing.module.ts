import { NgModule } from '@angular/core';
import { RouterModule } from '@angular/router';

@NgModule({
  imports: [
    RouterModule.forChild([
      {
        path: 'references',
        data: { pageTitle: 'legalReferentialApp.references.home.title' },
        loadChildren: () => import('./references/references.module').then(m => m.ReferencesModule),
      },
      /* jhipster-needle-add-entity-route - JHipster will add entity modules routes here */
    ]),
  ],
})
export class EntityRoutingModule {}
