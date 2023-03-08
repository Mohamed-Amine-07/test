import { TestBed } from '@angular/core/testing';
import { HttpResponse } from '@angular/common/http';
import { HttpClientTestingModule } from '@angular/common/http/testing';
import { ActivatedRouteSnapshot, ActivatedRoute, Router, convertToParamMap } from '@angular/router';
import { RouterTestingModule } from '@angular/router/testing';
import { of } from 'rxjs';

import { IRecipientRoutingCode } from '../recipient-routing-code.model';
import { RecipientRoutingCodeService } from '../service/recipient-routing-code.service';

import { RecipientRoutingCodeRoutingResolveService } from './recipient-routing-code-routing-resolve.service';

describe('RecipientRoutingCode routing resolve service', () => {
  let mockRouter: Router;
  let mockActivatedRouteSnapshot: ActivatedRouteSnapshot;
  let routingResolveService: RecipientRoutingCodeRoutingResolveService;
  let service: RecipientRoutingCodeService;
  let resultRecipientRoutingCode: IRecipientRoutingCode | null | undefined;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [HttpClientTestingModule, RouterTestingModule.withRoutes([])],
      providers: [
        {
          provide: ActivatedRoute,
          useValue: {
            snapshot: {
              paramMap: convertToParamMap({}),
            },
          },
        },
      ],
    });
    mockRouter = TestBed.inject(Router);
    jest.spyOn(mockRouter, 'navigate').mockImplementation(() => Promise.resolve(true));
    mockActivatedRouteSnapshot = TestBed.inject(ActivatedRoute).snapshot;
    routingResolveService = TestBed.inject(RecipientRoutingCodeRoutingResolveService);
    service = TestBed.inject(RecipientRoutingCodeService);
    resultRecipientRoutingCode = undefined;
  });

  describe('resolve', () => {
    it('should return IRecipientRoutingCode returned by find', () => {
      // GIVEN
      service.find = jest.fn(id => of(new HttpResponse({ body: { id } })));
      mockActivatedRouteSnapshot.params = { id: 123 };

      // WHEN
      routingResolveService.resolve(mockActivatedRouteSnapshot).subscribe(result => {
        resultRecipientRoutingCode = result;
      });

      // THEN
      expect(service.find).toBeCalledWith(123);
      expect(resultRecipientRoutingCode).toEqual({ id: 123 });
    });

    it('should return null if id is not provided', () => {
      // GIVEN
      service.find = jest.fn();
      mockActivatedRouteSnapshot.params = {};

      // WHEN
      routingResolveService.resolve(mockActivatedRouteSnapshot).subscribe(result => {
        resultRecipientRoutingCode = result;
      });

      // THEN
      expect(service.find).not.toBeCalled();
      expect(resultRecipientRoutingCode).toEqual(null);
    });

    it('should route to 404 page if data not found in server', () => {
      // GIVEN
      jest.spyOn(service, 'find').mockReturnValue(of(new HttpResponse<IRecipientRoutingCode>({ body: null })));
      mockActivatedRouteSnapshot.params = { id: 123 };

      // WHEN
      routingResolveService.resolve(mockActivatedRouteSnapshot).subscribe(result => {
        resultRecipientRoutingCode = result;
      });

      // THEN
      expect(service.find).toBeCalledWith(123);
      expect(resultRecipientRoutingCode).toEqual(undefined);
      expect(mockRouter.navigate).toHaveBeenCalledWith(['404']);
    });
  });
});
