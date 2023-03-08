import { TestBed } from '@angular/core/testing';
import { HttpClientTestingModule, HttpTestingController } from '@angular/common/http/testing';

import { IRecipientRoutingCode } from '../recipient-routing-code.model';
import {
  sampleWithRequiredData,
  sampleWithNewData,
  sampleWithPartialData,
  sampleWithFullData,
} from '../recipient-routing-code.test-samples';

import { RecipientRoutingCodeService, RestRecipientRoutingCode } from './recipient-routing-code.service';

const requireRestSample: RestRecipientRoutingCode = {
  ...sampleWithRequiredData,
  modificationDate: sampleWithRequiredData.modificationDate?.toJSON(),
};

describe('RecipientRoutingCode Service', () => {
  let service: RecipientRoutingCodeService;
  let httpMock: HttpTestingController;
  let expectedResult: IRecipientRoutingCode | IRecipientRoutingCode[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [HttpClientTestingModule],
    });
    expectedResult = null;
    service = TestBed.inject(RecipientRoutingCodeService);
    httpMock = TestBed.inject(HttpTestingController);
  });

  describe('Service methods', () => {
    it('should find an element', () => {
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.find(123).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should create a RecipientRoutingCode', () => {
      // eslint-disable-next-line @typescript-eslint/no-unused-vars
      const recipientRoutingCode = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(recipientRoutingCode).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a RecipientRoutingCode', () => {
      const recipientRoutingCode = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(recipientRoutingCode).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a RecipientRoutingCode', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of RecipientRoutingCode', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a RecipientRoutingCode', () => {
      const expected = true;

      service.delete(123).subscribe(resp => (expectedResult = resp.ok));

      const req = httpMock.expectOne({ method: 'DELETE' });
      req.flush({ status: 200 });
      expect(expectedResult).toBe(expected);
    });

    describe('addRecipientRoutingCodeToCollectionIfMissing', () => {
      it('should add a RecipientRoutingCode to an empty array', () => {
        const recipientRoutingCode: IRecipientRoutingCode = sampleWithRequiredData;
        expectedResult = service.addRecipientRoutingCodeToCollectionIfMissing([], recipientRoutingCode);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(recipientRoutingCode);
      });

      it('should not add a RecipientRoutingCode to an array that contains it', () => {
        const recipientRoutingCode: IRecipientRoutingCode = sampleWithRequiredData;
        const recipientRoutingCodeCollection: IRecipientRoutingCode[] = [
          {
            ...recipientRoutingCode,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addRecipientRoutingCodeToCollectionIfMissing(recipientRoutingCodeCollection, recipientRoutingCode);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a RecipientRoutingCode to an array that doesn't contain it", () => {
        const recipientRoutingCode: IRecipientRoutingCode = sampleWithRequiredData;
        const recipientRoutingCodeCollection: IRecipientRoutingCode[] = [sampleWithPartialData];
        expectedResult = service.addRecipientRoutingCodeToCollectionIfMissing(recipientRoutingCodeCollection, recipientRoutingCode);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(recipientRoutingCode);
      });

      it('should add only unique RecipientRoutingCode to an array', () => {
        const recipientRoutingCodeArray: IRecipientRoutingCode[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const recipientRoutingCodeCollection: IRecipientRoutingCode[] = [sampleWithRequiredData];
        expectedResult = service.addRecipientRoutingCodeToCollectionIfMissing(recipientRoutingCodeCollection, ...recipientRoutingCodeArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const recipientRoutingCode: IRecipientRoutingCode = sampleWithRequiredData;
        const recipientRoutingCode2: IRecipientRoutingCode = sampleWithPartialData;
        expectedResult = service.addRecipientRoutingCodeToCollectionIfMissing([], recipientRoutingCode, recipientRoutingCode2);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(recipientRoutingCode);
        expect(expectedResult).toContain(recipientRoutingCode2);
      });

      it('should accept null and undefined values', () => {
        const recipientRoutingCode: IRecipientRoutingCode = sampleWithRequiredData;
        expectedResult = service.addRecipientRoutingCodeToCollectionIfMissing([], null, recipientRoutingCode, undefined);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(recipientRoutingCode);
      });

      it('should return initial array if no RecipientRoutingCode is added', () => {
        const recipientRoutingCodeCollection: IRecipientRoutingCode[] = [sampleWithRequiredData];
        expectedResult = service.addRecipientRoutingCodeToCollectionIfMissing(recipientRoutingCodeCollection, undefined, null);
        expect(expectedResult).toEqual(recipientRoutingCodeCollection);
      });
    });

    describe('compareRecipientRoutingCode', () => {
      it('Should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareRecipientRoutingCode(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('Should return false if one entity is null', () => {
        const entity1 = { id: 123 };
        const entity2 = null;

        const compareResult1 = service.compareRecipientRoutingCode(entity1, entity2);
        const compareResult2 = service.compareRecipientRoutingCode(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('Should return false if primaryKey differs', () => {
        const entity1 = { id: 123 };
        const entity2 = { id: 456 };

        const compareResult1 = service.compareRecipientRoutingCode(entity1, entity2);
        const compareResult2 = service.compareRecipientRoutingCode(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('Should return false if primaryKey matches', () => {
        const entity1 = { id: 123 };
        const entity2 = { id: 123 };

        const compareResult1 = service.compareRecipientRoutingCode(entity1, entity2);
        const compareResult2 = service.compareRecipientRoutingCode(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
