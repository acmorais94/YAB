import { Document } from 'mongoose';
export type ProductDocument = Product & Document;
export declare class Product {
    id: number;
    enabled: boolean;
    code: string;
    description: string;
    shortDescription: string;
    reference: string;
    mainProductCode: string;
    barCode: string;
    factoryCode: string;
    brandCode: string;
    packaging: string;
    packagingQuantity: number;
    createdAt: string;
    updatedAt: string;
}
export declare const ProductSchema: import("mongoose").Schema<any, import("mongoose").Model<any, any, any, any, any, any, any>, {}, {}, {}, {}, import("mongoose").DefaultSchemaOptions, {
    [x: number]: unknown;
    [x: symbol]: unknown;
    [x: string]: unknown;
}, Document<unknown, {}, {
    [x: number]: unknown;
    [x: symbol]: unknown;
    [x: string]: unknown;
}, {
    id: string;
}, import("mongoose").DefaultSchemaOptions> & Omit<{
    [x: number]: unknown;
    [x: symbol]: unknown;
    [x: string]: unknown;
} & Required<{
    _id: unknown;
}> & {
    __v: number;
}, "id"> & {
    id: string;
}, unknown, {
    [x: number]: {};
    [x: symbol]: {};
    [x: string]: {};
} & Required<{
    _id: unknown;
}> & {
    __v: number;
}>;
