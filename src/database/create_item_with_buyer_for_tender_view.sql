-- public.item_with_buyer_for_tender source

CREATE OR REPLACE VIEW public.item_with_buyer_for_tender
AS SELECT item.tender_id,
    item.class_id,
    item.class_desc AS item_desc,
    procuringentity.seao_name AS buyer
   FROM item
     JOIN procuringentity ON procuringentity.tender_id = item.tender_id;